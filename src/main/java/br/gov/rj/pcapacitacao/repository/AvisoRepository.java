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

    @Query("select o.nrOrdenacao from AvisoEntity o order by o.nrOrdenacao")
    public List<Long> getNrOrdenacaoList();

    List<AvisoEntity> findByDsTitulo(String dsTitulo);
}
