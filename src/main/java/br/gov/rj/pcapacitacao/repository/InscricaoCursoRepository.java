package br.gov.rj.pcapacitacao.repository;

import java.util.List;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import java.util.List;
import java.util.Optional;
import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;

@Repository
public interface InscricaoCursoRepository extends JpaRepository<InscricaoCursoEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    @Query("select ic from InscricaoCursoEntity ic\n" +
            " inner join TurmaEntity t on t.idTurma = ic.turma.idTurma\n" +
            " where ic.conta.id = ?1 and t.idTurma = ?2 and ic.statusInscricao in (0, 1) and ic.statusAndamento not in (3, 4)")
    List<InscricaoCursoEntity> obterInscricoesByContaCurso(Long idConta, Long idTurma);
    
    long countByStatusAndamento(StatusAndamentoCursoEnum statusAndamento);
    
    @Query("select count(ic) from InscricaoCursoEntity ic\n"
    		+ " where ic.dtCancelamento is null\n")
    long totalInscricoes();
    
    

    @Query("select ic from InscricaoCursoEntity ic\n" +
           " where ic.conta.id = :idConta")
    List<InscricaoCursoEntity> obterInscricoesByConta(@Param(value = "idConta") Long idConta);

    @Query("select ic from InscricaoCursoEntity ic\n" +
            " where ic.contaAdm.id = :idConta")
    List<InscricaoCursoEntity> obterInscricoesByContaAdm(@Param(value = "idConta") Long idConta);
    
    Optional<InscricaoCursoEntity> findFirstByTurma_IdTurma(Long idTurma);

    @Query(value = "select count(*) from PORTAL_CAPACITACAO.TB_INSCRICAO_CURSO where id_turma in(?1)",  nativeQuery = true)
    long obterQuantidadeInscricoesCurso(List<Long> turmasId);

}
