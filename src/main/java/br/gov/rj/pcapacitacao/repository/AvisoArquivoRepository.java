package br.gov.rj.pcapacitacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.gov.rj.pcapacitacao.model.entity.AvisoArquivoEntity;

@Repository
public interface AvisoArquivoRepository extends JpaRepository<AvisoArquivoEntity, Long> {
    @Modifying
    @Query("delete from AvisoArquivoEntity o where o.aviso.id = ?1")
    int removerArquivos(Long id);
}
