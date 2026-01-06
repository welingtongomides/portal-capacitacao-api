package br.gov.rj.pcapacitacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloLinksConteudoEntity;

@Repository
public interface ModuloLinksConteudoRepository extends JpaRepository<ModuloLinksConteudoEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    void deleteByModulo(ModuloEntity entity);
}
