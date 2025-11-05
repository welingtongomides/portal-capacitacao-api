package br.gov.rj.pcapacitacao.service;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.AvisoArquivoDto;
import br.gov.rj.pcapacitacao.model.dto.AvisoDto;
import br.gov.rj.pcapacitacao.model.dto.AvisoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.entity.AvisoArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;
import br.gov.rj.pcapacitacao.repository.AvisoArquivoRepository;
import br.gov.rj.pcapacitacao.repository.AvisoRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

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

    public Boolean incluirAviso(AvisoDto avisoDto) throws ApplicationException {
        // Não permitir títulos repetidos
        List<AvisoEntity> lista = avisoRepository.findByDsTitulo(avisoDto.getDsTitulo());

        if (!lista.isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG040);
        }

        AvisoEntity aviso = new AvisoEntity();
        aviso.setDsTitulo(avisoDto.getDsTitulo());
        aviso.setPublicado(avisoDto.getPublicado());
        aviso.setNrOrdenacao(avisoDto.getNrOrdenacao());
        aviso.setDtAtualizacao(LocalDateTime.now());
        aviso.setDtCriacao(LocalDateTime.now());

        AvisoArquivoEntity avisoArquivo;

        for (AvisoArquivoDto arquivo : avisoDto.getArquivos()) {
            avisoArquivo = new AvisoArquivoEntity();
            avisoArquivo.setAviso(aviso);
            avisoArquivo.setArquivo(arquivoService.confirmaArquivoUpload(arquivo.getIdAvisoArquivo()));
            aviso.setArquivos(new ArrayList<>());
            aviso.getArquivos().add(avisoArquivo);
        }


        avisoRepository.save(aviso);

        return Boolean.TRUE;
    }

    public Boolean alterarAviso(AvisoDto avisoDto) throws ApplicationException {
        // Não permitir títulos repetidos
        List<AvisoEntity> lista = avisoRepository.findByDsTitulo(avisoDto.getDsTitulo());

        if (!lista.isEmpty()) {
            for (AvisoEntity aviso : lista) {
                if (!aviso.getIdAviso().equals(avisoDto.getIdAviso())) {
                    throw new NegocioException(MessageKeyEnum.MSG040);
                }
            }
        }

        AvisoEntity aviso = avisoRepository.findById(avisoDto.getIdAviso()).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
        aviso.setDsTitulo(avisoDto.getDsTitulo());
        aviso.setPublicado(avisoDto.getPublicado());
        aviso.setNrOrdenacao(avisoDto.getNrOrdenacao());
        aviso.setDtAtualizacao(LocalDateTime.now());
        aviso.setDtCriacao(LocalDateTime.now());

        if (avisoDto.getArquivos() != null) {
            AvisoArquivoEntity avisoArquivo;
            for (AvisoArquivoDto arq : avisoDto.getArquivos()) {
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

        return Boolean.TRUE;
    }

    public Boolean excluirAviso(Long id) throws NegocioException {
        AvisoEntity aviso = avisoRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
        try {
            avisoRepository.delete(aviso);
        } catch (Exception e) {
            throw new NegocioException(MessageKeyEnum.MSG041);
        }

        return Boolean.TRUE;
    }

    public PageableRespDto<AvisoDto> pesquisarAvisos(AvisoFiltroDto filtro) {
        String dsTitulo = filtro.getDsTitulo() == null ? null : "%" + filtro.getDsTitulo().toUpperCase() + "%";
        Page<Object[]> page = avisoRepository.findAllAvisos(dsTitulo, filtro.getPublicado(),
                PageRequest.of(filtro.getPageNumber() - 1, filtro.getPageSize(),
                        Sort.by(Sort.Direction.ASC, "nrOrdenacao")));

        PageableRespDto<AvisoDto> pageMap = new PageableRespDto<>();
        AvisoDto newDto;

        List<AvisoDto> avisos = new ArrayList<>();

        for (Object[] entity : page.getContent()) {
            newDto = new AvisoDto();
            newDto.setIdAviso((Long) entity[0]);
            newDto.setDsTitulo((String) entity[1]);
            newDto.setPublicado((Boolean) entity[2]);
            newDto.setNrOrdenacao((Long) entity[3]);
            avisos.add(newDto);
        }

        pageMap.setContent(avisos);
        pageMap.setPageNumber(filtro.getPageNumber());
        pageMap.setPageSize(page.getSize());
        pageMap.setNumberOfElements(page.getNumberOfElements());
        pageMap.setTotalElements(Integer.decode(Long.toString(page.getTotalElements())));
        pageMap.setTotalPages(page.getTotalPages());

        return pageMap;
    }

    public Long obterTotalAvisos() {
        return avisoRepository.count();
    }

    public AvisoDto obterAviso(Long id) throws NegocioException {
        AvisoEntity aviso = avisoRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
        AvisoDto dto = new AvisoDto();
        dto.setIdAviso(aviso.getIdAviso());
        dto.setDsTitulo(aviso.getDsTitulo());
        dto.setNrOrdenacao(aviso.getNrOrdenacao());
        dto.setDtCriacao(aviso.getDtCriacao());
        dto.setDtAtualizacao(aviso.getDtAtualizacao());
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
}

