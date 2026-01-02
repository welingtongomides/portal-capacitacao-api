package br.gov.rj.pcapacitacao.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoArquivoReqDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoReqDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoRespDto;
import br.gov.rj.pcapacitacao.model.entity.AvisoArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;
import br.gov.rj.pcapacitacao.model.mapper.AvisoMapper;
import br.gov.rj.pcapacitacao.repository.AvisoArquivoRepository;
import br.gov.rj.pcapacitacao.repository.AvisoRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class AvisoService {
    private AvisoRepository avisoRepository;
    private AvisoArquivoRepository avisoArquivoRepository;
    private ArquivoService arquivoService;
    private AvisoMapper mapper;

    @Transactional
    public AvisoRespDto incluir(AvisoReqDto avisoDto) throws ApplicationException {
        if (avisoDto.getId() != null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        // Não permitir títulos repetidos
        List<AvisoEntity> lista = avisoRepository.findByTitulo(avisoDto.getTitulo());

        if (!lista.isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG040);
        }

        Optional<Long> max = avisoRepository.maxOrdem();
        Long ultimaOrdem = max.isEmpty() ? null : max.get();
        AvisoEntity aviso = mapper.toEntity(avisoDto);

        if (aviso.getPublicado()) {
            aviso.setDataPublicacao(LocalDateTime.now());
        } else {
            aviso.setDataPublicacao(null);
        }

        AvisoArquivoEntity avisoArquivo;

        for (AvisoArquivoReqDto arquivo : avisoDto.getArquivos()) {
            avisoArquivo = new AvisoArquivoEntity();
            avisoArquivo.setAviso(aviso);
            avisoArquivo.setArquivo(arquivoService.confirmaArquivoUpload(arquivo.getArquivo().getId()));
            aviso.setArquivos(new ArrayList<>());
            aviso.getArquivos().add(avisoArquivo);
        }

        aviso = avisoRepository.save(aviso);

        if (ultimaOrdem != null && ultimaOrdem.longValue() != aviso.getOrdem().longValue()) {
            realizarOrdenacao(aviso);
        }

        return mapper.toDto(aviso);
    }

    @Transactional
    public AvisoRespDto alterar(Long id, AvisoReqDto avisoDto) throws ApplicationException {
        if (id.compareTo(avisoDto.getId()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        // Não permitir títulos repetidos
        List<AvisoEntity> lista = avisoRepository.findByTitulo(avisoDto.getTitulo());

        if (!lista.isEmpty()) {
            for (AvisoEntity aviso : lista) {
                if (!aviso.getId().equals(avisoDto.getId())) {
                    throw new NegocioException(MessageKeyEnum.MSG040);
                }
            }
        }

        AvisoEntity aviso = avisoRepository.findById(avisoDto.getId()).orElseThrow(() -> new RecursoNaoEncontradoException());
        boolean ordemAlterada = avisoDto.getOrdem().compareTo(aviso.getOrdem()) != 0;

        aviso.setTitulo(avisoDto.getTitulo());
        aviso.setDescricao(avisoDto.getDescricao());
        aviso.setPublicado(avisoDto.getPublicado());
        aviso.setOrdem(avisoDto.getOrdem());

        if (aviso.getPublicado()) {
            aviso.setDataPublicacao(LocalDateTime.now());
        } else {
            aviso.setDataPublicacao(null);
        }

        if (avisoDto.getArquivos() != null) {
            AvisoArquivoEntity avisoArquivo;
            for (AvisoArquivoReqDto arq : avisoDto.getArquivos()) {
                // exclui arquivo
                if (arq.getAtivo().equals("N")) {
                    AvisoArquivoEntity arqAviso = avisoArquivoRepository.findById(arq.getId()).get();
                    avisoArquivoRepository.deleteById(arq.getId());
                    aviso.getArquivos().remove(arqAviso);
                    arquivoService.remover(arq.getArquivo().getId());
                }

                // inclui novo arquivo
                if (arq.getAtivo().equals("A")) {
                    avisoArquivo = new AvisoArquivoEntity();
                    avisoArquivo.setAviso(aviso);
                    avisoArquivo.setArquivo(arquivoService.confirmaArquivoUpload(arq.getArquivo().getId()));
                    if (aviso.getArquivos() == null) {
                        aviso.setArquivos(new ArrayList<>());
                    }
                    aviso.getArquivos().add(avisoArquivo);
                }
            }
        }

        aviso = avisoRepository.save(aviso);

        if (ordemAlterada) {
            realizarOrdenacao(aviso);
        }

        return mapper.toDto(aviso);
    }

    @Transactional
    public Boolean excluir(Long id) throws RecursoNaoEncontradoException, NegocioException {
        AvisoEntity aviso = avisoRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());

        try {
            avisoArquivoRepository.removerArquivos(id);
            for (AvisoArquivoEntity arquivo: aviso.getArquivos()) {
                arquivoService.remover(arquivo.getArquivo().getId());
            }
            avisoRepository.delete(aviso);
        } catch (Exception e) {
            throw new NegocioException(MessageKeyEnum.MSG041);
        }

        return Boolean.TRUE;
    }

    public List<AvisoItemListRespDto> listar() {
        List<AvisoItemListRespDto> result = avisoRepository.findAvisoList();
        return result;
    }

    public PageableRespDto<AvisoItemRespDto> pesquisar(AvisoFiltroDto filtro) {
        DynamicParameters parameters = DynamicParameters.get();
        String titulo = filtro.getTitulo() == null ? null : filtro.getTitulo().toUpperCase();
        parameters.appendLike("titulo", titulo);
        if (filtro.getPublicado() != null && !filtro.getPublicado().equals("T")) {
            parameters.appendSimNao("publicado", filtro.getPublicado().equals("S"));
        }

        Integer count = mapper.toInteger(avisoRepository.findOneNative("aviso-paginado-count", parameters));

        PageableRespDto<AvisoItemRespDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

        List<AvisoItemRespDto> itens = mapper.toMapNativeAviso(avisoRepository.findNative("aviso-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
    }

    public Long ultimaOrdem() {
        Optional<Long> max = avisoRepository.maxOrdem();
        return max.isEmpty() ? 0 : max.get();
    }

    public AvisoRespDto obter(Long id) throws RecursoNaoEncontradoException {
        AvisoEntity aviso = avisoRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
        return mapper.toDto(aviso);
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public void realizarOrdenacao(AvisoEntity entity) {
        Long ordem = 1L;
        for (AvisoEntity ordemAtual : avisoRepository.findAll(Sort.by("ordem"))) {
            if (entity.getId().equals(ordemAtual.getId())) {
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

