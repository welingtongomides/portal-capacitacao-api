package br.gov.rj.pcapacitacao.repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.AulaEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface AulaRepository extends JpaRepository<AulaEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    void deleteAllByModuloIn(List<ModuloEntity> moduloEntities);

    Page<AulaEntity> findAllByModuloId(Long idModulo, PageRequest pageable);
}
