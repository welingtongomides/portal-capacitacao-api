package br.gov.rj.pcapacitacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.gov.rj.pcapacitacao.model.entity.TrilhaAprendizadoTipologiaEntity;

@Repository
public interface TrilhaAprendizagemTipologiaRepository extends JpaRepository<TrilhaAprendizadoTipologiaEntity, Long> {
    @Modifying
    @Query("delete from TrilhaAprendizadoTipologiaEntity o where o.tipologia.id = ?1")
    int removerTipologias(Long id);
}
