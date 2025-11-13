package br.gov.rj.pcapacitacao.repository;

import br.gov.rj.pcapacitacao.model.entity.TrilhaAprendizadoArquivoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TrilhaAprendizagemArquivoRepository extends JpaRepository<TrilhaAprendizadoArquivoEntity, Long> {
    @Modifying
    @Query("delete from TrilhaAprendizadoArquivoEntity o where o.trilhaAprendizagem.id = ?1")
    int removerArquivos(Long id);
}
