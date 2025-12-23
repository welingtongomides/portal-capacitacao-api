package br.gov.rj.pcapacitacao.repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import br.gov.rj.pcapacitacao.model.entity.TurmaEntity;
import br.gov.rj.pcapacitacao.model.enums.StatusTurmaEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TurmaRepository extends JpaRepository<TurmaEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    @Query("select o from TurmaEntity o where o.curso.id = :cursoId and (:status is null or o.statusInscricaoTurma = :status) order by o.curso.id desc")
    List<TurmaEntity> findAllByCursoId(@Param(value = "cursoId") Long cursoId, @Param(value = "status") StatusTurmaEnum status);

    void deleteAllByCursoId(Long cursoId);

}
