package br.gov.rj.pcapacitacao.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.TurmaEntity;
import br.gov.rj.pcapacitacao.model.enums.StatusTurmaEnum;

@Repository
public interface TurmaRepository extends JpaRepository<TurmaEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    @Query("select o from TurmaEntity o where o.curso.id = :cursoId and (:status is null or o.statusInscricaoTurma = :status) order by o.curso.id desc")
    List<TurmaEntity> findAllByCursoIdAndStatusTurma(@Param(value = "cursoId") Long cursoId, @Param(value = "status") StatusTurmaEnum status);

    @Query("select o from TurmaEntity o where o.curso.id = :cursoId order by o.curso.id desc")
    List<TurmaEntity> findAllByCursoId(@Param(value = "cursoId") Long cursoId);

    void deleteAllByCursoId(Long cursoId);

    @Modifying
    @Query("""
                update TurmaEntity turma
                   set turma.statusInscricaoTurma = :novoStatus,
                       turma.dataAtualizacao = CURRENT_TIMESTAMP
                 where turma.dataInicioTurma < :dataLimite
                   and turma.statusInscricaoTurma = :statusAtual
            """)
    int atualizarStatusTurmaDeEmbreveParaAberto(@Param("statusAtual") StatusTurmaEnum statusAtual,
                                                @Param("novoStatus") StatusTurmaEnum novoStatus,
                                                @Param("dataLimite") LocalDate dataLimite);

    @Modifying
    @Query("""
                update TurmaEntity turma
                   set turma.statusInscricaoTurma   = :novoStatus,
                       turma.dataAtualizacao        = CURRENT_TIMESTAMP
                 where turma.dataFimTurma           < :dataLimite
                   and turma.statusInscricaoTurma   = :statusAtual
            """)
    int atualizarStatusTurmaDeAbertoParaEncerrado(@Param("statusAtual") StatusTurmaEnum statusAtual,
                                                @Param("novoStatus") StatusTurmaEnum novoStatus,
                                                @Param("dataLimite") LocalDate dataLimite);

}
