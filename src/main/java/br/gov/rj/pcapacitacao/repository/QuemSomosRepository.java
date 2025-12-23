package br.gov.rj.pcapacitacao.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.QuemSomosEntity;


@Repository
public interface QuemSomosRepository extends JpaRepository<QuemSomosEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    @Query("select o from QuemSomosEntity o where o.publicado = ?1 order by o.ordenacao")
    List<QuemSomosEntity> findAllByPublicadoOrderByOrdenacaoAsc(Boolean publicado);
    Optional<QuemSomosEntity> findFirstByTituloEqualsIgnoreCase(String titulo);
    Optional<QuemSomosEntity> findFirstByTituloEqualsIgnoreCaseAndIdNotIn(String titulo, List<Long> ids);

    @Query(value = "SELECT max(t.ordenacao) FROM QuemSomosEntity t")
    Optional<Integer> maxOrdem();

}
