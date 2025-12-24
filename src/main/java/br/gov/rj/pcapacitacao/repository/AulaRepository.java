package br.gov.rj.pcapacitacao.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.AulaEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;


@Repository
public interface AulaRepository extends JpaRepository<AulaEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    void deleteAllByModuloIn(List<ModuloEntity> moduloEntities);

    Page<AulaEntity> findAllByModuloId(Long idModulo, PageRequest pageable);

    @Query("select o from AulaEntity o where o.modulo.id = ?1")
    List<AulaEntity> findAllByModuloId(Long idModulo);
}
