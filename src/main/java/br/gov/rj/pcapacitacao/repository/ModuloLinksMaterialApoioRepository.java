package br.gov.rj.pcapacitacao.repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloLinksMaterialApoioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModuloLinksMaterialApoioRepository extends JpaRepository<ModuloLinksMaterialApoioEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    void deleteByModulo(ModuloEntity entity);
}
