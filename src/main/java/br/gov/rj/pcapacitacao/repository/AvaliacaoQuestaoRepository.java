package br.gov.rj.pcapacitacao.repository;

import br.gov.rj.pcapacitacao.model.entity.AvaliacaoQuestaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface AvaliacaoQuestaoRepository extends JpaRepository<AvaliacaoQuestaoEntity, Long> {

    List<AvaliacaoQuestaoEntity> findAllByAvaliacaoCursoId(Long avaliacaoCursoId);

}

