package br.gov.rj.pcapacitacao.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.gov.rj.pcapacitacao.model.entity.ContaCursoFavoritoEntity;

@Repository
public interface ContaCursoFavoritoRepository extends JpaRepository<ContaCursoFavoritoEntity, Long> {
	
	Optional<ContaCursoFavoritoEntity> 
    findByConta_IdAndCurso_Id(Long idConta, Long idCurso);
	
	long deleteByConta_IdAndCurso_Id(Long idConta, Long idCurso);

}
