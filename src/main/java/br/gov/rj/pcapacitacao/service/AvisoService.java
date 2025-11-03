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
import br.gov.rj.pcapacitacao.model.enums.TipoArquivoEnum;
import br.gov.rj.pcapacitacao.repository.AvisoArquivoRepository;
import br.gov.rj.pcapacitacao.repository.AvisoRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serial;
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

    public Boolean incluirAviso(AvisoDto avisoDto, List<MultipartFile> files) throws NegocioException {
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

        if (files != null && !files.isEmpty()) {
            AvisoArquivoEntity  avisoArquivo;

            for (MultipartFile file : files) {
                avisoArquivo = new AvisoArquivoEntity();
                avisoArquivo.setAviso(aviso);
                avisoArquivo.setArquivo(arquivoService.incluir(null, arquivoService.resolveTipoArquivo(file.getContentType()), file));
                aviso.setArquivos(new ArrayList<>());
                aviso.getArquivos().add(avisoArquivo);
            }
        }

        avisoRepository.save(aviso);

        return Boolean.TRUE;
    }

    public Boolean alterarAviso(AvisoDto avisoDto, List<MultipartFile> files) throws ApplicationException {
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
            for (AvisoArquivoDto arq : avisoDto.getArquivos()) {
                if (arq.getFlAtivo().equals("N")) {
                    aviso.getArquivos().clear();
                    avisoArquivoRepository.deleteById(arq.getIdAvisoArquivo());
                    arquivoService.remover(arq.getArquivo().getId());
                }
            }
        }

        if (files != null && !files.isEmpty()) {
            AvisoArquivoEntity  avisoArquivo;

            for (MultipartFile file : files) {
                avisoArquivo = new AvisoArquivoEntity();
                avisoArquivo.setAviso(aviso);
                avisoArquivo.setArquivo(arquivoService.incluir(null, arquivoService.resolveTipoArquivo(file.getContentType()), file));
                aviso.setArquivos(new ArrayList<>());
                aviso.getArquivos().add(avisoArquivo);
            }
        }

        avisoRepository.save(aviso);

        return Boolean.TRUE;
    }

    public Boolean excluirAviso(Long id) throws NegocioException {
        AvisoEntity aviso = avisoRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
        avisoRepository.delete(aviso);

        return Boolean.TRUE;
    }

    public PageableRespDto<AvisoDto> pesquisarAvisos(AvisoFiltroDto filtro) {
        Page<AvisoEntity> page = avisoRepository.findAll(getAvisoSpecification(filtro),
                PageRequest.of(filtro.getPageNumber() - 1, filtro.getPageSize(),
                        Sort.by(Sort.Direction.ASC, "nrOrdenacao")));

        PageableRespDto<AvisoDto> pageMap = new PageableRespDto<>();
        AvisoDto newDto;

        List<AvisoDto> avisos = new ArrayList<>();

        for (AvisoEntity entity : page.getContent()) {
            newDto = new AvisoDto();
            BeanUtils.copyProperties(entity, newDto);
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

    private Specification<AvisoEntity> getAvisoSpecification(AvisoFiltroDto filtro) {
        return new Specification<>() {
            @Serial
            private static final long serialVersionUID = 1L;

            @Override
            public Predicate toPredicate(Root<AvisoEntity> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder builder) {
                final List<Predicate> predicates = new ArrayList<>();

                if (filtro.getDsTitulo() != null) {
                    String value = "%" + filtro.getDsTitulo().toUpperCase() + "%";
                    predicates.add(builder.like(builder.upper(root.get("dsTitulo")), value));
                }
                if (filtro.getPublicado() != null) {
                    predicates.add(builder.equal(root.get("publicado"), filtro.getPublicado()));
                }

                Predicate[] predicatesArray = new Predicate[predicates.size()];

                return builder.and(predicates.toArray(predicatesArray));
            }
        };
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

