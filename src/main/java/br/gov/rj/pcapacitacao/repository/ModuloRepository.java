package br.gov.rj.pcapacitacao.repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import br.gov.rj.pcapacitacao.model.entity.TurmaEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModuloRepository extends JpaRepository<ModuloEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    Page<ModuloEntity> findAllByCursoId(Long cursoId, Pageable pageable);
    List<ModuloEntity> findAllByCursoId(Long cursoId);

    void deleteAllByCursoId(Long cursoId);

}
