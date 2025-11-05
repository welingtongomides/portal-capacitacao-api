package br.gov.rj.pcapacitacao.repository;

import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AvisoRepository extends JpaRepository<AvisoEntity, Long>, JpaSpecificationExecutor<AvisoEntity> {
    @Query("select o.idAviso, o.dsTitulo, o.publicado, o.nrOrdenacao from AvisoEntity o where (?1 is null or upper(o.dsTitulo) like ?1) and (o.publicado = ?2)")
    Page<Object[]> findAllAvisos(String dsTitulo, Boolean publicado, Pageable pageable);

    List<AvisoEntity> findByDsTitulo(String dsTitulo);
}
