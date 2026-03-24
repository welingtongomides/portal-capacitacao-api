package br.gov.rj.pcapacitacao.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.ContaPerfilEntity;




@Repository
public interface ContaPerfilRepository extends JpaRepository<ContaPerfilEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

	List<ContaPerfilEntity> findByConta(ContaEntity conta);
	
	List<ContaPerfilEntity> findByIdKeyCloak(String idKeyCloak); 
}
