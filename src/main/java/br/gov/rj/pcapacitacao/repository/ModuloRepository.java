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
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;

@Repository
public interface ModuloRepository extends JpaRepository<ModuloEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    Page<ModuloEntity> findAllByCursoIdOrderByOrdenacaoAsc(Long cursoId, Pageable pageable);

    List<ModuloEntity> findAllByCursoIdOrderByOrdenacaoAsc(Long cursoId);

    void deleteAllByCursoId(Long cursoId);

    @Query("""
            select max(t.ordenacao)
            from ModuloEntity t
            where t.curso.id = :cursoId
            """)
    Optional<Integer> maxOrdemByCursoId(Long cursoId);

    @Query("""
            select m
            from ModuloEntity m
            where m.curso.id = :cursoId and m.publicado = true
            order by m.ordenacao asc
            """)
    List<ModuloEntity> buscarModulosPublicados(Long cursoId);

}
