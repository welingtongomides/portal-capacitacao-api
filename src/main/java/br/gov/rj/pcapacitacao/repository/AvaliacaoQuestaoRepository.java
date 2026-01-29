package br.gov.rj.pcapacitacao.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.gov.rj.pcapacitacao.model.entity.AvaliacaoQuestaoEntity;


@Repository
public interface AvaliacaoQuestaoRepository extends JpaRepository<AvaliacaoQuestaoEntity, Long> {

    List<AvaliacaoQuestaoEntity> findAllByAvaliacaoCursoId(Long avaliacaoCursoId);

}

