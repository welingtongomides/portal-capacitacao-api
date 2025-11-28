package br.gov.rj.pcapacitacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface CursoRepository extends JpaRepository<CursoEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    @Query(value = "select count(*) from rl_curso_tipologia where id_tipologia_curso = ?1",  nativeQuery = true)
    long obterQtdCursoByTipologia(Long tipologia);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "DELETE FROM PORTAL_CAPACITACAO.RL_CURSO_TIPOLOGIA WHERE ID_CURSO = :idCurso")
    void removeRelacaoCursoTipologia(Long idCurso);
}
