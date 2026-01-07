package br.gov.rj.pcapacitacao.repository;

import br.gov.rj.pcapacitacao.model.entity.AndamentoCursoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AndamentoCursoRepository extends JpaRepository<AndamentoCursoEntity, Long> {
    @Query("SELECT a FROM AndamentoCursoEntity a WHERE a.inscricaoCurso.id = :idInscricao AND a.aula.id = :idAula")
    AndamentoCursoEntity findByInscricaoAndAula(Long idInscricao, Long idAula);

    @Query("select o from AndamentoCursoEntity o where o.inscricaoCurso.id = ?1 and o.id = o.inscricaoCurso.idUltimoAndamento")
    AndamentoCursoEntity findAndamentoCorrente(Long idInscricao);

    @Query("""
                select a
                from AndamentoCursoEntity a
                join fetch a.aula
                where a.inscricaoCurso.id = :idInscricao
            """)
    List<AndamentoCursoEntity> findAllByInscricao(@Param("idInscricao") Long idInscricao);

}
