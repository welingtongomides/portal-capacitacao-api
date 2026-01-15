package br.gov.rj.pcapacitacao.repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.AvaliacaoCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.FeedbackCursoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FeedbackCursoRepository extends JpaRepository<FeedbackCursoEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    @Query(value = "select count(*) from portal_capacitacao.tb_feedback_curso where ds_avaliacao is not null", nativeQuery = true)
    Optional<Long> getCountComentario();
}
