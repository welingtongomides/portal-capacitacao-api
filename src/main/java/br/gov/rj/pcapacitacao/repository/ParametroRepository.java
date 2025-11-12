package br.gov.rj.pcapacitacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.ParametroEntity;


@Repository
public interface ParametroRepository extends JpaRepository<ParametroEntity, String>, DynamicQueryRepository, DynamicNativeQueryRepository {
	
}
