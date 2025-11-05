package br.gov.rj.pcapacitacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.gov.rj.pcapacitacao.model.entity.AvisoArquivoEntity;

@Repository
public interface AvisoArquivoRepository extends JpaRepository<AvisoArquivoEntity, Long> {
}
