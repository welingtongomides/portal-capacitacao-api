package br.gov.rj.pcapacitacao.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.enums.StatusCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusTurmaEnum;

@Repository
public interface CursoRepository extends JpaRepository<CursoEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    @Query(value = "select count(*) from rl_curso_tipologia where id_tipologia_curso = ?1",  nativeQuery = true)
    long obterQtdCursoByTipologia(Long tipologia);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "DELETE FROM PORTAL_CAPACITACAO.RL_CURSO_TIPOLOGIA WHERE ID_CURSO = :idCurso")
    void removeRelacaoCursoTipologia(Long idCurso);
    
    long countByStatusCurso(StatusCursoEnum statusCurso);
    
    @Query("select distinct c.cargaHoraria from CursoEntity c order by c.cargaHoraria asc")
    List<Integer> listaCargaHoraria(); 

    @Query(value = """
           select c.id_curso, c.NM_TITULO_CURSO
           from tb_curso c
           where c.id_curso in (
               select t.id_curso
               from TB_INSCRICAO_CURSO ic
               inner join tb_turma t on t.ID_TURMA = ic.ID_TURMA
               where ic.id_conta = ?1 and ic.st_andamento = ?2
           )
           order by c.NM_TITULO_CURSO
        """, nativeQuery = true)
    List obterMeusCursos(Long idConta, Integer stAndamento);
    
    @Modifying
    @Query(nativeQuery = true, value = """
			update PORTAL_CAPACITACAO.TB_INSCRICAO_CURSO set ST_ANDAMENTO = 5
			where id_inscricao_curso in (
			    select ic.id_inscricao_curso
			    from PORTAL_CAPACITACAO.TB_INSCRICAO_CURSO ic
			             inner join PORTAL_CAPACITACAO.TB_TURMA t on t.id_turma = ic.id_turma
			             inner join PORTAL_CAPACITACAO.TB_CURSO c on c.id_curso = t.id_curso
			    where ic.ST_ANDAMENTO in (0,1,2)
				  and c.fl_suspencao_abandono = 'S'
			      and ic.DT_INSCRICAO + c.QT_PRAZO_CONCLUSAO < sysdate)
            """)
    void suspenderCursoAbandonado();

}
