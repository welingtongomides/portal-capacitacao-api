package br.gov.rj.pcapacitacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.gov.rj.pcapacitacao.model.entity.AndamentoCursoEntity;

@Repository
public interface AndamentoCursoRepository extends JpaRepository<AndamentoCursoEntity, Long> {
    @Query("SELECT a FROM AndamentoCursoEntity a WHERE a.inscricaoCurso.id = :idInscricao AND a.aula.id = :idAula")
    AndamentoCursoEntity findByInscricaoAndAula(Long idInscricao, Long idAula);

    @Query("select o from AndamentoCursoEntity o where o.inscricaoCurso.id = ?1 and o.id = o.inscricaoCurso.idUltimoAndamento")
    AndamentoCursoEntity findAndamentoCorrente(Long idInscricao);
}
