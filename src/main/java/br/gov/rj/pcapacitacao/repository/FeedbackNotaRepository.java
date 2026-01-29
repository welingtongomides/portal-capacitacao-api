package br.gov.rj.pcapacitacao.repository;

import br.gov.rj.pcapacitacao.model.entity.FeedbackNotaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface FeedbackNotaRepository extends JpaRepository<FeedbackNotaEntity, Long> {
    @Modifying
    @Query(value = "delete from tb_feedback_nota where id_feedback_curso = ?1", nativeQuery = true)
    int removerNotasByIdNota(Long id);
}
