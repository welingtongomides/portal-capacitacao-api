package br.gov.rj.pcapacitacao.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.PaginaAulaEntity;


@Repository
public interface PaginaAulaRepository extends JpaRepository<PaginaAulaEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    @Query("select p from PaginaAulaEntity p where p.aula.id = ?1 order by p.ordenacao")
    List<PaginaAulaEntity> findAllByAulaIdOrderByOrdenacaoAsc(Long idAula);

    @Query("select p from PaginaAulaEntity p where p.aula.id = ?1 and p.publicado = ?2 order by p.ordenacao")
    List<PaginaAulaEntity> findAllByAulaIdAndPublicadoOrderByOrdenacaoAsc(Long idAula, Boolean publicado);

    Optional<PaginaAulaEntity> findFirstByTituloEqualsIgnoreCaseAndAulaId(String titulo,Long idAula);

    Optional<PaginaAulaEntity> findFirstByTituloEqualsIgnoreCaseAndAulaIdAndIdNotIn(String titulo,Long idAula, List<Long> ids);

    @Query("select max(p.ordenacao) from PaginaAulaEntity p where p.aula.id = ?1")
    Optional<Integer> maxOrdem(Long idAula);

    @Query("select case when count(p) > 0 then true else false end " +
           "from PaginaAulaEntity p where p.aula.id = ?1 and p.publicado = true")
    boolean existsPublicadaByAulaId(Long idAula);
}
