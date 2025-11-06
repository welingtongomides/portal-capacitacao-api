package br.gov.rj.pcapacitacao.repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AvisoRepository extends JpaRepository<AvisoEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    List<AvisoEntity> findByTitulo(String dsTitulo);

    @Query(value = "SELECT max(t.ordem) FROM AvisoEntity t")
    Optional<Integer> maxOrdem();

    @Modifying
    @Query(value = "update tb_aviso set nr_ordenacao = nr_ordenacao + 1 where nr_ordenacao >= ?2 and id_aviso <> ?1", nativeQuery = true)
    int updateOrdemToPosterior(Long idAviso, Long ordem);

    @Modifying
    @Query(value = "update tb_aviso set nr_ordenacao = nr_ordenacao - 1 where nr_ordenacao > ?2 and id_aviso <> ?1", nativeQuery = true)
    int updateOrdemToAnterior(Long idAviso, Long ordem);
}
