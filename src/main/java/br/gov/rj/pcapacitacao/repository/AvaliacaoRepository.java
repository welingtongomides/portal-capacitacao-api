package br.gov.rj.pcapacitacao.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.AvaliacaoEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;

@Repository
public interface AvaliacaoRepository extends JpaRepository<AvaliacaoEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    Optional<AvaliacaoEntity> findFirstByNomeIgnoreCase(String nome);

    Page<AvaliacaoEntity> findAllByModuloIdOrderByOrdenacaoAsc(Long idModulo, Pageable pageable);

    Optional<AvaliacaoEntity> findFirstByNomeEqualsIgnoreCaseAndIdNotIn(String nome, List<Long> ids);

    void deleteAllByModuloIn(List<ModuloEntity> moduloEntities);

    @Query(value = "SELECT max(t.ordenacao) FROM AvaliacaoEntity t")
    Optional<Integer> maxOrdem();
}
