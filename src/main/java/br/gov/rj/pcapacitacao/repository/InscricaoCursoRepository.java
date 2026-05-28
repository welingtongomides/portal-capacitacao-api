package br.gov.rj.pcapacitacao.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;

@Repository
public interface InscricaoCursoRepository extends JpaRepository<InscricaoCursoEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    @Query(value = """
        select ic.*
        from GESCAP.TB_INSCRICAO_CURSO ic
        inner join GESCAP.TB_TURMA t on t.ID_TURMA = ic.ID_TURMA and t.ID_TURMA = ?2
        where ic.ID_CONTA = ?1 and ic.ST_INSCRICAO in (0,1,2) and ic.ST_ANDAMENTO not in (3,4,5)
    """, nativeQuery = true)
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

    @Query(value = "select count(*) from GESCAP.TB_INSCRICAO_CURSO where id_turma in(?1)",  nativeQuery = true)
    long obterQuantidadeInscricoesCurso(List<Long> turmasId);

    @Query("select ic from InscricaoCursoEntity ic where ic.numeroControle = ?1")
    InscricaoCursoEntity findByNuControle(String nuControle);


    //---------- METRICAS ALUNO ----------
    @Query(value = "SELECT count(*) FROM GESCAP.TB_INSCRICAO_CURSO WHERE ID_CONTA  = ?1",  nativeQuery = true)
    Long qtdInscricoesRealizadas_metricaAluno(Long idConta);

    @Query(value = "SELECT count(*) FROM GESCAP.TB_INSCRICAO_CURSO WHERE ST_ANDAMENTO = ?1 AND ID_CONTA  = ?2",  nativeQuery = true)
    Long qtdCursosEmAndamento_metricaAluno(Integer idStAndamento, Long idConta);

    @Query(value = "SELECT count(*) FROM GESCAP.TB_INSCRICAO_CURSO WHERE ST_ANDAMENTO = ?1 AND ID_CONTA  = ?2",  nativeQuery = true)
    Long qtdCursosConcluidos_metricaAluno(Integer idStAndamento, Long idConta);

    @Query(value = "" +
            "   SELECT sum(curso.QT_CARGA_HORARIA)                                                                      " +
            "           FROM        GESCAP.TB_INSCRICAO_CURSO   ic                                          " +
            "           INNER JOIN  GESCAP.TB_TURMA             turma ON turma.ID_TURMA  = ic.ID_TURMA      " +
            "           INNER JOIN  GESCAP.TB_CURSO             curso ON curso.ID_CURSO  = turma.ID_CURSO   " +
            "   WHERE   1=1                                                                                             " +
            "           AND         ic.ST_INSCRICAO = ?1                                                                " +
            "           AND         ic.ST_ANDAMENTO = ?2                                                                " +
            "           AND         ic.ID_CONTA     = ?3                                                                ",
            nativeQuery = true)
    Long qtdCargaHorariaRealizada_metricaAluno(Integer idStInscricao, Integer idStAndamento, Long idConta);
    //----------------------------------------



    //----------  METRICAS INSTRUTOR ----------
    @Query(value = "SELECT count(*) from (SELECT id_conta FROM GESCAP.TB_INSCRICAO_CURSO GROUP BY id_conta)",  nativeQuery = true)
    Long qtdAlunosAtivos_metricaInstrutor();

    @Query(value = "SELECT count(*) FROM GESCAP.TB_INSCRICAO_CURSO WHERE ST_ANDAMENTO = ?1",  nativeQuery = true)
    Long qtdCursosEmAndamento_metricaInstrutor(Integer idStAndamento);

    @Query(value = "SELECT count(*) FROM GESCAP.TB_INSCRICAO_CURSO WHERE ST_ANDAMENTO = ?1",  nativeQuery = true)
    Long qtdCursosConcluidos_metricaInstrutor(Integer idStAndamento);

    @Query(value = "" +
            "   SELECT sum(curso.QT_CARGA_HORARIA)                                                                      " +
            "           FROM        GESCAP.TB_INSCRICAO_CURSO   ic                                          " +
            "           INNER JOIN  GESCAP.TB_TURMA             turma ON turma.ID_TURMA  = ic.ID_TURMA      " +
            "           INNER JOIN  GESCAP.TB_CURSO             curso ON curso.ID_CURSO  = turma.ID_CURSO   " +
            "   WHERE   1=1                                                                                             " +
            "           AND         ic.ST_INSCRICAO = ?1                                                                " +
            "           AND         ic.ST_ANDAMENTO = ?2                                                                ",
            nativeQuery = true)
    Long qtdCargaHorariaRealizada_metricaInstrutor(Integer idStInscricao, Integer idStAndamento);
    //----------------------------------------



    // ---------- METRICAS ADM ----------
    @Query(value = "SELECT count(*) FROM GESCAP.tb_conta",  nativeQuery = true)
    Long qtdUsuariosCadastrados_metricasAdm();

    @Query(value = "SELECT count(*) from(SELECT id_conta FROM GESCAP.TB_INSCRICAO_CURSO GROUP BY id_conta)",  nativeQuery = true)
    Long qtdAlunosAtivos_metricasAdm();

    @Query(value = "SELECT count(*) FROM GESCAP.TB_CURSO WHERE FL_PUBLICADO = 'S'",  nativeQuery = true)
    Long qtdCursosCriados_metricasAdm();

    //TODO: ainda não temos a tabela que guarda os certificados para fazer a consulta
    @Query(value = "SELECT 0 FROM dual",  nativeQuery = true)
    Long qtdCertificadosEmitidos_metricasAdm();
    //----------------------------------------


    @Query(value = "select min(dt_inscricao) from gescap.TB_INSCRICAO_CURSO", nativeQuery = true)
    LocalDate obterMenorDataInscricao();
    
    @Modifying
    @Query(nativeQuery = true, value = """
			update GESCAP.TB_INSCRICAO_CURSO set ST_ANDAMENTO = 5, DT_REGISTRO_ABANDONO = SYSDATE
			where id_inscricao_curso in (
			    select ic.id_inscricao_curso
			    from GESCAP.TB_INSCRICAO_CURSO ic
			             inner join GESCAP.TB_TURMA t on t.id_turma = ic.id_turma
			             inner join GESCAP.TB_CURSO c on c.id_curso = t.id_curso
			    where ic.ST_ANDAMENTO in (0,1,2)
				  and c.fl_suspencao_abandono = 'S'
			      and NVL(ic.DT_INICIO,ic.DT_INSCRICAO) + c.QT_PRAZO_CONCLUSAO < sysdate)
            """)
    void suspenderIncricaoCursoAbandonado();
    
    @Query( nativeQuery = true, value = """
				select  ic.ID_INSCRICAO_CURSO, 
		                ic.ID_CONTA, 
		                ic.ID_CONTA_ADM, 
		                ic.DT_INSCRICAO, 
		                ic.DT_ATUALIZACAO, 
		                ic.DT_CANCELAMENTO, 
		                ic.ID_TURMA, 
		                ic.ST_INSCRICAO, 
		                ic.ST_ANDAMENTO, 
		                ic.ID_ULTIMO_ANDAMENTO, 
		                ic.DT_INICIO, 
		                ic.DT_CONCLUSAO, 
		                ic.ST_MOTIVO_CANCELAMENTO, 
		                ic.NU_INSCRICAO, 
		                ic.NR_CONTROLE, 
		                ic.ST_CANCELAMENTO_ADM, 
		                ic.VL_NOTA_FINAL, ic.DT_REGISTRO_ABANDONO
				     from GESCAP.TB_INSCRICAO_CURSO ic
				     inner join GESCAP.TB_TURMA t on t.ID_turma = ic.id_turma
				     inner join GESCAP.TB_CURSO c on c.ID_CURSO = t.ID_CURSO
				where ic.ST_ANDAMENTO = 5
				  and ic.id_conta = :idConta
				  and t.id_curso = :idCurso
				  and nvl(ic.DT_INICIO, ic.DT_INSCRICAO) + c.QT_PRAZO_CONCLUSAO + c.NR_DIAS_BLOQUEIO_INSCR >= SYSDATE
            """)
    InscricaoCursoEntity temCursoSuspensoPorAbandono(@Param(value = "idConta") Long idConta, 
    		                                         @Param(value = "idCurso") Long idCurso);

    @Query(value = "select count(*) from gescap.tb_inscricao_curso where id_turma = ?1 and st_andamento in (0,1,2,3)", nativeQuery = true)
    Long getQuantidadeInscritosTurma(Long idTurma);

    @Query(value = """
            select ic.id_inscricao_curso, sum(a.qt_tentativas) - sum(ac.qt_tentativas) as qt_tentativas_restantes
     from rl_avaliacao_curso ac
              inner join tb_inscricao_curso ic on ic.id_inscricao_curso = ac.id_inscricao_curso
              inner join tb_avaliacao a on a.id_avaliacao = ac.id_avaliacao
     where ic.id_inscricao_curso = ?1
     group by ic.id_inscricao_curso
     """, nativeQuery = true)
    Object[][] getQuantidadeTentativasRestantes(Long idInscricao);
}
