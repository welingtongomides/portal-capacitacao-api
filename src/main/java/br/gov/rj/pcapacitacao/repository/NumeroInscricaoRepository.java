package br.gov.rj.pcapacitacao.repository;

import br.gov.rj.pcapacitacao.model.entity.NumeroInscricaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NumeroInscricaoRepository extends JpaRepository<NumeroInscricaoEntity, String> {

}
