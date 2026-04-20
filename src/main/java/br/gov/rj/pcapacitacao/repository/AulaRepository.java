package br.gov.rj.pcapacitacao.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AulaCursoRespDto;
import br.gov.rj.pcapacitacao.model.entity.AulaEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;


@Repository
public interface AulaRepository extends JpaRepository<AulaEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    void deleteAllByModuloIn(List<ModuloEntity> moduloEntities);

    Page<AulaEntity> findAllByModuloIdOrderByOrdenacaoAsc(Long idModulo, PageRequest pageable);

    List<AulaEntity> findAllByModuloIdOrderByOrdenacaoAsc(Long idModulo);

    @Query("""
            select new br.gov.rj.pcapacitacao.model.dto.inscricao.AulaCursoRespDto(
                a.id,
                ac.id,
                a.titulo)
            from AulaEntity a
            left outer join AndamentoCursoEntity ac on ac.aula.id = a.id and ac.inscricaoCurso.id = ?1
            where a.modulo.id = ?2
            """)
    List<AulaCursoRespDto> findByInscricaoModulo(Long idInscricao, Long idModulo);

    @Query("select a.id, a.titulo, a.descricao from AulaEntity a where a.id = ?1")
    List<Object[]> findAsItem(Long id);

    @Query("""
            select max(t.ordenacao)
            from AulaEntity t
            where t.modulo.id = :moduloId
            """)
    Optional<Integer> maxOrdemByModuloId(Long moduloId);

    @Query("""
            select a
            from AulaEntity a
            where a.modulo.id in :idsModulos and a.publicado = true
            order by a.ordenacao asc
            """)
    List<AulaEntity> buscarAulasPublicadasPorModulos(List<Long> idsModulos);
}
