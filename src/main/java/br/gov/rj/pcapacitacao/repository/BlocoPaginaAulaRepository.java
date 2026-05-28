package br.gov.rj.pcapacitacao.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.BlocoPaginaAulaEntity;


@Repository
public interface BlocoPaginaAulaRepository extends JpaRepository<BlocoPaginaAulaEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    @Query(value = "SELECT max(t.ordenacao) FROM BlocoPaginaAulaEntity t where t.paginaAula.id = ?1")
    Optional<Integer> maxOrdem(Long idPaginaAula);
}
