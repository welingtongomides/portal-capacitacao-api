package br.gov.rj.pcapacitacao.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.TipologiaTrilhaEntity;

@Repository
public interface TipologiaTrilhaRepository extends JpaRepository<TipologiaTrilhaEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    List<TipologiaTrilhaEntity> findByTitulo(String titulo);

    @Query(value = "SELECT max(t.ordenacao) FROM TipologiaTrilhaEntity t")
    Optional<Long> maxOrdem();
}
