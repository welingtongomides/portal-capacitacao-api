package br.gov.rj.pcapacitacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.PerfilLogadoEntity;



@Repository
public interface PerfilLogadoRepository extends JpaRepository<PerfilLogadoEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

}
