package br.gov.rj.pcapacitacao.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.BlocoQuemSomosEntity;


@Repository
public interface BlocoQuemSomosRepository extends JpaRepository<BlocoQuemSomosEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    @Query(value = "SELECT count(*) FROM BlocoQuemSomosEntity t where t.quemSomos.id = ?1")
    Optional<Long> maxOrdem(Long id);
}
