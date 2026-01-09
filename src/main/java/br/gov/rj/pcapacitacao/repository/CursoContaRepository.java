package br.gov.rj.pcapacitacao.repository;

import br.gov.rj.pcapacitacao.model.entity.CursoContaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CursoContaRepository extends JpaRepository<CursoContaEntity, Long> {

}
