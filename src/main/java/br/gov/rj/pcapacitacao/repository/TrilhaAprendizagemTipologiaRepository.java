package br.gov.rj.pcapacitacao.repository;

import br.gov.rj.pcapacitacao.model.entity.TrilhaAprendizadoArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.TrilhaAprendizadoTipologiaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TrilhaAprendizagemTipologiaRepository extends JpaRepository<TrilhaAprendizadoTipologiaEntity, Long> {
    @Modifying
    @Query("delete from TrilhaAprendizadoTipologiaEntity o where o.tipologia.id = ?1")
    int removerTipologias(Long id);
}
