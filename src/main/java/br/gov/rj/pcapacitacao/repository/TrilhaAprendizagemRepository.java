package br.gov.rj.pcapacitacao.repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.TrilhaAprendizagemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TrilhaAprendizagemRepository extends JpaRepository<TrilhaAprendizagemEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    List<TrilhaAprendizagemEntity> findByTitulo(String dsTitulo);

    @Query(value = "SELECT max(t.ordenacao) FROM TrilhaAprendizagemEntity t")
    Optional<Long> maxOrdem();
}
