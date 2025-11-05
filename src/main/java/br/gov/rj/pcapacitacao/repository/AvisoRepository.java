package br.gov.rj.pcapacitacao.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;

@Repository
public interface AvisoRepository extends JpaRepository<AvisoEntity, Long>, JpaSpecificationExecutor<AvisoEntity> {

    @Query("select o.nrOrdenacao from AvisoEntity o order by o.nrOrdenacao")
    public List<Long> getNrOrdenacaoList();

    List<AvisoEntity> findByDsTitulo(String dsTitulo);
}
