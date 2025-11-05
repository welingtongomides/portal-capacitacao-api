package br.gov.rj.pcapacitacao.service;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.perguntafrequente.PerguntaFrequenteDto;
import br.gov.rj.pcapacitacao.model.entity.PerguntaFrequenteEntity;
import br.gov.rj.pcapacitacao.repository.PerguntaFrequenteRepository;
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

import java.io.Serial;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
@Data
public class PerguntaFrequenteService {
    @Autowired
    PerguntaFrequenteRepository perguntaFrequenteRepository;

    public Boolean incluirPergunta(PerguntaFrequenteDto perguntaDto) throws NegocioException {
        // Não permitir perguntas repetidas
        List<PerguntaFrequenteEntity> lista = perguntaFrequenteRepository.findByDsPergunta(perguntaDto.getDsPergunta());

        if (!lista.isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG043);
        }

        PerguntaFrequenteEntity pergunta = new PerguntaFrequenteEntity();
        pergunta.setDsPergunta(perguntaDto.getDsPergunta());
        pergunta.setDsResposta(perguntaDto.getDsResposta());
        pergunta.setPublicado(perguntaDto.getPublicado());
        pergunta.setNrOrdenacao(perguntaDto.getNrOrdenacao());
        pergunta.setDtAtualizacao(LocalDateTime.now());
        pergunta.setDtCriacao(LocalDateTime.now());

        perguntaFrequenteRepository.save(pergunta);

        return Boolean.TRUE;
    }

    public Boolean alterarPergunta(PerguntaFrequenteDto perguntaDto) throws NegocioException {
        // Não permitir perguntas repetidas
        List<PerguntaFrequenteEntity> lista = perguntaFrequenteRepository.findByDsPergunta(perguntaDto.getDsPergunta());

        if (!lista.isEmpty()) {
            for (PerguntaFrequenteEntity pergunta : lista) {
                if (!pergunta.getIdPerguntaFrequente().equals(perguntaDto.getIdPerguntaFrequente())) {
                    throw new NegocioException(MessageKeyEnum.MSG043);
                }
            }
        }

        PerguntaFrequenteEntity pergunta = perguntaFrequenteRepository.findById(perguntaDto.getIdPerguntaFrequente()).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
        pergunta.setDsPergunta(perguntaDto.getDsPergunta());
        pergunta.setDsResposta(perguntaDto.getDsResposta());
        pergunta.setNrOrdenacao(perguntaDto.getNrOrdenacao());
        pergunta.setDtAtualizacao(LocalDateTime.now());
        pergunta.setPublicado(perguntaDto.getPublicado());

        perguntaFrequenteRepository.save(pergunta);

        return Boolean.TRUE;
    }

    public Boolean excluirPergunta(Long id) throws NegocioException {
        PerguntaFrequenteEntity pergunta = perguntaFrequenteRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
        try {
        perguntaFrequenteRepository.delete(pergunta);
        } catch (Exception e) {
            throw new NegocioException(MessageKeyEnum.MSG041);
        }

        return Boolean.TRUE;
    }

    public PageableRespDto<PerguntaFrequenteDto> pesquisarPerguntas(PerguntaFiltroDto filtro) {
        String dsPergunta = filtro.getDsPergunta() == null ? null : "%" + filtro.getDsPergunta().toUpperCase() + "%";
        Page<Object[]> page = perguntaFrequenteRepository.findAllPerguntas(dsPergunta, filtro.getPublicado(),
                PageRequest.of(filtro.getPageNumber() - 1, filtro.getPageSize(),
                        Sort.by(Sort.Direction.ASC, "nrOrdenacao")));
        PageableRespDto<PerguntaFrequenteDto> pageMap = new PageableRespDto<>();
        PerguntaFrequenteDto newDto;

        List<PerguntaFrequenteDto> perguntas = new ArrayList<>();

        for (Object[] entity : page.getContent()) {
            newDto = new PerguntaFrequenteDto();
            newDto.setIdPerguntaFrequente((Long) entity[0]);
            newDto.setDsPergunta((String) entity[1]);
            newDto.setPublicado((Boolean) entity[2]);
            newDto.setNrOrdenacao((Long) entity[3]);

            perguntas.add(newDto);
        }

        pageMap.setContent(perguntas);
        pageMap.setPageNumber(filtro.getPageNumber());
        pageMap.setPageSize(page.getSize());
        pageMap.setNumberOfElements(page.getNumberOfElements());
        pageMap.setTotalElements(Integer.decode(Long.toString(page.getTotalElements())));
        pageMap.setTotalPages(page.getTotalPages());

        return pageMap;
    }

    public Long obterTotalPerguntas() {
        return perguntaFrequenteRepository.count();
    }

    private Specification<PerguntaFrequenteEntity> getPerguntaSpecification(PerguntaFiltroDto filtro) {
        return new Specification<>() {
            @Serial
            private static final long serialVersionUID = 1L;

            @Override
            public Predicate toPredicate(Root<PerguntaFrequenteEntity> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder builder) {
                final List<Predicate> predicates = new ArrayList<>();

                if (filtro.getDsPergunta() != null) {
                    String value = "%" + filtro.getDsPergunta().toUpperCase() + "%";
                    predicates.add(builder.like(builder.upper(root.get("dsPergunta")), value));
                }
                if (filtro.getPublicado() != null) {
                    predicates.add(builder.equal(root.get("publicado"), filtro.getPublicado()));
                }

                Predicate[] predicatesArray = new Predicate[predicates.size()];

                return builder.and(predicates.toArray(predicatesArray));
            }
        };
    }

    public PerguntaFrequenteDto obterPergunta(Long id) throws NegocioException {
        PerguntaFrequenteEntity pergunta = perguntaFrequenteRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
        PerguntaFrequenteDto dto = new PerguntaFrequenteDto();
        BeanUtils.copyProperties(pergunta, dto);
//        dto.setIdPerguntaFrequente(pergunta.getIdPerguntaFrequente());
//        dto.setDsPergunta(pergunta.getDsPergunta());
//        dto.setDsResposta(pergunta.getDsResposta());
//        dto.setNrOrdenacao(pergunta.getNrOrdenacao());
//        dto.setDtCriacao(pergunta.getDtCriacao());
//        dto.setDtAtualizacao(pergunta.getDtAtualizacao());
//        dto.setPublicado(pergunta.getPublicado());

        return dto;
    }
}
