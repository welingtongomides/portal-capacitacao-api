package br.gov.rj.pcapacitacao.service;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoArquivoDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoArquivoReqDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoReqDto;
import br.gov.rj.pcapacitacao.model.entity.AvisoArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;
import br.gov.rj.pcapacitacao.model.mapper.AvisoMapper;
import br.gov.rj.pcapacitacao.repository.AvisoArquivoRepository;
import br.gov.rj.pcapacitacao.repository.AvisoRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
@Data
public class AvisoService {

    @Autowired
    private AvisoRepository avisoRepository;
    @Autowired
    private AvisoArquivoRepository avisoArquivoRepository;
    @Autowired
    private ArquivoService arquivoService;

    private AvisoMapper mapper;

    @Transactional
    public Boolean incluirAviso(AvisoReqDto avisoDto) throws ApplicationException {
        // Não permitir títulos repetidos
        List<AvisoEntity> lista = avisoRepository.findByTitulo(avisoDto.getTitulo());

        if (!lista.isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG040);
        }

        Optional<Integer> max = avisoRepository.maxOrdem();
        Integer ultimaOrdem = max.isEmpty() ? null : max.get();

        AvisoEntity aviso = new AvisoEntity();
        aviso.setTitulo(avisoDto.getTitulo());
        aviso.setPublicado(avisoDto.getPublicado());
        aviso.setOrdem(avisoDto.getOrdem());
        aviso.setDataAtualizacao(LocalDateTime.now());
        aviso.setDataCriacao(LocalDateTime.now());

        AvisoArquivoEntity avisoArquivo;

        for (AvisoArquivoReqDto arquivo : avisoDto.getArquivos()) {
            avisoArquivo = new AvisoArquivoEntity();
            avisoArquivo.setAviso(aviso);
            avisoArquivo.setArquivo(arquivoService.confirmaArquivoUpload(arquivo.getIdAvisoArquivo()));
            aviso.setArquivos(new ArrayList<>());
            aviso.getArquivos().add(avisoArquivo);
        }

        aviso = avisoRepository.save(aviso);

        if (ultimaOrdem.longValue() != aviso.getOrdem().longValue()) {
            realizarOrdenacao(aviso);
        }

        return Boolean.TRUE;
    }

    @Transactional
    public Boolean alterarAviso(AvisoReqDto avisoDto) throws ApplicationException {
        // Não permitir títulos repetidos
        List<AvisoEntity> lista = avisoRepository.findByTitulo(avisoDto.getTitulo());

        if (!lista.isEmpty()) {
            for (AvisoEntity aviso : lista) {
                if (!aviso.getIdAviso().equals(avisoDto.getIdAviso())) {
                    throw new NegocioException(MessageKeyEnum.MSG040);
                }
            }
        }

        AvisoEntity aviso = avisoRepository.findById(avisoDto.getIdAviso()).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));

        boolean ordemAlterada = avisoDto.getOrdem().compareTo(aviso.getOrdem()) != 0;

        aviso.setTitulo(avisoDto.getTitulo());
        aviso.setPublicado(avisoDto.getPublicado());
        aviso.setOrdem(avisoDto.getOrdem());
        aviso.setDataAtualizacao(LocalDateTime.now());
        aviso.setDataCriacao(LocalDateTime.now());

        if (avisoDto.getArquivos() != null) {
            AvisoArquivoEntity avisoArquivo;
            for (AvisoArquivoReqDto arq : avisoDto.getArquivos()) {
                if (arq.getFlAtivo().equals("N")) {
                    avisoArquivoRepository.deleteById(arq.getIdAvisoArquivo());
                    arquivoService.remover(arq.getArquivo().getId());
                }

                if (arq.getFlAtivo().equals("A")) {
                    avisoArquivo = new AvisoArquivoEntity();
                    avisoArquivo.setAviso(aviso);
                    avisoArquivo.setArquivo(arquivoService.confirmaArquivoUpload(arq.getArquivo().getId()));
                    aviso.setArquivos(new ArrayList<>());
                    if (aviso.getArquivos() == null) {
                        aviso.setArquivos(new ArrayList<>());
                    }
                    aviso.getArquivos().add(avisoArquivo);
                }
            }
        }

        avisoRepository.save(aviso);

        if (ordemAlterada) {
            realizarOrdenacao(aviso);
        }

        return Boolean.TRUE;
    }

    @Transactional
    public Boolean excluirAviso(Long id) throws NegocioException {
        AvisoEntity aviso = avisoRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));

        try {
            avisoRepository.delete(aviso);

        } catch (Exception e) {
            throw new NegocioException(MessageKeyEnum.MSG041);
        }

        return Boolean.TRUE;
    }

    public PageableRespDto<AvisoItemRespDto> pesquisarAvisos(AvisoFiltroDto filtro) {
        DynamicParameters parameters = DynamicParameters.get();
        String titulo = filtro.getTitulo() == null ? null : filtro.getTitulo().toUpperCase();
        parameters.appendLike("titulo", titulo);
        parameters.appendSimNao("publicado", filtro.getPublicado());

        Integer count = mapper.toInteger(avisoRepository.findOneNative("aviso-paginado-count", parameters));

        PageableRespDto<AvisoItemRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

        List<AvisoItemRespDto> itens = mapper.toMapNativeAviso(avisoRepository.findNative("aviso-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
    }

    public Long obterTotalAvisos() {
        return avisoRepository.count();
    }

    public AvisoRespDto obterAviso(Long id) throws NegocioException {
        AvisoEntity aviso = avisoRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
        AvisoRespDto dto = new AvisoRespDto();
        dto.setIdAviso(aviso.getIdAviso());
        dto.setTitulo(aviso.getTitulo());
        dto.setOrdem(aviso.getOrdem());
        dto.setDataCriacao(aviso.getDataCriacao());
        dto.setDataAtualizacao(aviso.getDataAtualizacao());
        dto.setPublicado(aviso.getPublicado());

        if (aviso.getArquivos() != null && aviso.getArquivos().size() > 0) {
            dto.setArquivos(new ArrayList<>());
            AvisoArquivoDto arqdto;
            ArquivoRespDto arquivo;

            for (AvisoArquivoEntity arq : aviso.getArquivos()) {
                arqdto = new AvisoArquivoDto();
                arqdto.setIdAvisoArquivo(arq.getIdAvisoArquivo());
                arquivo = new ArquivoRespDto();
                arquivo.setId(arq.getArquivo().getId());
                arquivo.setNome(arq.getArquivo().getNome());
                arquivo.setDataCadastro(arq.getArquivo().getDataCadastro());
                arquivo.setTipo(arq.getArquivo().getTipo());
                arquivo.setIsTemporario(arq.getArquivo().getIsTemporario());
                arqdto.setArquivo(arquivo);
                arqdto.setFlAtivo("S");
                dto.getArquivos().add(arqdto);
            }
        }

        return dto;
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    private void realizarOrdenacao(AvisoEntity entity) {
        Long ordem = 1L;
        for (AvisoEntity ordemAtual : avisoRepository.findAll(Sort.by("ordem"))) {
            if (entity.getIdAviso().equals(ordemAtual.getIdAviso())) {
                continue;
            }
            if (entity.getOrdem().equals(ordem)) {
                ordem++;
            }
            if (!ordemAtual.getOrdem().equals(ordem)) {
                ordemAtual.setOrdem(ordem);
                avisoRepository.save(ordemAtual);
            }
            ordem++;
        }
    }
}

