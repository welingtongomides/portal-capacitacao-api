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
    @Query(value = "select count(*) from portal_capacitacao.tb_feedback_curso", nativeQuery = true)
    Optional<Long> getCountComentario();

    @Query(value = """
            select count(*)
            from portal_capacitacao.tb_feedback_curso
            inner join portal_capacitacao.tb_inscricao_curso ic on ic.id_inscricao_curso = tb_feedback_curso.id_inscricao_curso
            inner join portal_capacitacao.tb_turma t on t.id_turma = ic.id_turma
            inner join portal_capacitacao.tb_curso c on c.id_curso = t.id_curso and c.id_curso in (
                select cc.id_curso from portal_capacitacao.rl_curso_conta cc where cc.id_conta = ?1)
        """, nativeQuery = true)
    Optional<Long> getCountComentarioByInstrutor(Long id);

    Optional<FeedbackCursoEntity> findByInscricaoCursoId(Long inscricaoCursoId);
}
