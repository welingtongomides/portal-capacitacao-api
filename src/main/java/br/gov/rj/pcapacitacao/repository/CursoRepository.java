package br.gov.rj.pcapacitacao.repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.TipologiaCursoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CursoRepository extends JpaRepository<CursoEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    @Query(value = "select c.*\n" +
            " from tb_curso c\n" +
            " inner join rl_curso_tipologia rct on rct.ID_curso = c.ID_CURSO\n" +
            " where rct.id_tipologia_curso = ?1",  nativeQuery = true)
    List<CursoEntity> findByIdTipologia(Long idTipologia);
}
