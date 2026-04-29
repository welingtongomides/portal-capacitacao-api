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

    Optional<AvaliacaoEntity> findFirstByNomeIgnoreCaseAndModuloId(String nome, Long moduloId);

    Page<AvaliacaoEntity> findAllByModuloIdOrderByOrdenacaoAsc(Long idModulo, Pageable pageable);

    List<AvaliacaoEntity> findAllByModuloIdOrderByOrdenacaoAsc(Long idModulo);

    Optional<AvaliacaoEntity> findFirstByNomeEqualsIgnoreCaseAndIdNotIn(String nome, List<Long> ids);

    void deleteAllByModuloIn(List<ModuloEntity> moduloEntities);

    @Query("""
            select max(t.ordenacao)
            from AvaliacaoEntity t
            where t.modulo.id = :moduloId
            """)
    Optional<Integer> maxOrdemByModuloId(Long moduloId);

    @Query("""
            select av
            from AvaliacaoEntity av
            where av.modulo.id in :idsModulos and av.publicado = true
            order by av.ordenacao asc
            """)
    List<AvaliacaoEntity> buscarAvaliacoesPublicadasPorModulos(List<Long> idsModulos);

    boolean existsByModuloIdAndPublicadoTrue(Long moduloId);
}
