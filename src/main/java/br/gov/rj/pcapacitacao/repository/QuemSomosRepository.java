package br.gov.rj.pcapacitacao.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.QuemSomosEntity;


@Repository
public interface QuemSomosRepository extends JpaRepository<QuemSomosEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    List<QuemSomosEntity> findAllByPublicado(Boolean publicado);
    Optional<QuemSomosEntity> findFirstByTituloEqualsIgnoreCase(String titulo);
    Optional<QuemSomosEntity> findFirstByTituloEqualsIgnoreCaseAndIdNotIn(String titulo, List<Long> ids);

}
