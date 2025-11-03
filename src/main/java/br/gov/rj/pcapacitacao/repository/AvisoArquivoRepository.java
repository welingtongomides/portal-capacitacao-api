package br.gov.rj.pcapacitacao.repository;

import br.gov.rj.pcapacitacao.model.entity.AvisoArquivoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AvisoArquivoRepository extends JpaRepository<AvisoArquivoEntity, Long> {
}
