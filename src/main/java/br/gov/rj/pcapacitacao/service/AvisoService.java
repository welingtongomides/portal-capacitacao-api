package br.gov.rj.pcapacitacao.service;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import com.google.common.collect.Lists;
import java.time.LocalDateTime;

import br.gov.rj.pcapacitacao.model.dto.AvisoDto;
import br.gov.rj.pcapacitacao.model.dto.AvisoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
@Data
public class AvisoService {

    @Autowired
    private AvisoRepository avisoRepository;

    public Boolean incluirAviso(AvisoDto avisoDto, Map<String, MultipartFile> arquivosMultipart) throws NegocioException {
        AvisoEntity aviso = new AvisoEntity();
        LocalDateTime dtAtual = LocalDateTime.now();
        aviso.setDsTitulo(avisoDto.getDsTitulo());
        aviso.setFlPublicado(avisoDto.getFlPublicado());
        aviso.setNrOrdenacao(avisoDto.getNrOrdenacao());
        aviso.setDtCriacao(dtAtual);
        aviso.setDtAtualizacao(dtAtual);
        // aviso.setArquivos(Lists.newArrayList());

        avisoRepository.save(aviso);

        return Boolean.TRUE;
    }

    public Boolean alterarAviso(AvisoDto avisoDto, Map<String, MultipartFile> arquivosMultipart) throws NegocioException {
        AvisoEntity aviso = avisoRepository.findById(avisoDto.getId()).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
        LocalDateTime dtAtual = LocalDateTime.now();
        aviso.setDsTitulo(avisoDto.getDsTitulo());
        aviso.setFlPublicado(avisoDto.getFlPublicado());
        aviso.setNrOrdenacao(avisoDto.getNrOrdenacao());
        aviso.setDtCriacao(dtAtual);
        aviso.setDtAtualizacao(dtAtual);
        // aviso.setArquivos(Lists.newArrayList());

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
                PageRequest.of(filtro.getPageNumber(), filtro.getPageSize(),
                        Sort.by(filtro.getSortDirection().equals("asc") ? Sort.Direction.ASC : Sort.Direction.DESC, filtro.getSortColumn())));

        PageableRespDto<AvisoDto> pageMap = new PageableRespDto<>();
        AvisoDto newDto;
        List<AvisoDto> avisos = new ArrayList<>();

        for (AvisoEntity avisoEntity : page.getContent()) {
            newDto = new AvisoDto();
            BeanUtils.copyProperties(avisoEntity, newDto);
            avisos.add(newDto);
        }

        pageMap.setContent(avisos);
        pageMap.setPageNumber(page.getNumber());
        pageMap.setPageSize(page.getSize());
        pageMap.setNumberOfElements(page.getNumberOfElements());
        pageMap.setTotalElements(Integer.decode(Long.toString(page.getTotalElements())));
        pageMap.setTotalPages(page.getTotalPages());

        return pageMap;
    }

    private Specification<AvisoEntity> getAvisoSpecification(AvisoFiltroDto filtro) {
        return new Specification<AvisoEntity>() {
            private static final long serialVersionUID = 1L;

            @Override
            public Predicate toPredicate(Root<AvisoEntity> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder builder) {
                final List<Predicate> predicates = new ArrayList<>();

                if (filtro.getDsTitulo() != null) {
                    String value = "%" + filtro.getDsTitulo().toUpperCase() + "%";
                    predicates.add(builder.like(builder.upper(root.get("dsTitulo")), value));
                }
                if (filtro.getFlPublicado() != null) {
                    predicates.add(builder.equal(root.get("flPublicado"), filtro.getFlPublicado()));
                }

                Predicate[] predicatesArray = new Predicate[predicates.size()];

                return builder.and(predicates.toArray(predicatesArray));
            }
        };
    }
}

