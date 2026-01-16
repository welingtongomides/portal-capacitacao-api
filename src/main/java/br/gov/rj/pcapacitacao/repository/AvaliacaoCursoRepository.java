package br.gov.rj.pcapacitacao.repository;

import br.gov.rj.pcapacitacao.model.dto.inscricao.AvaliacaoCursoRespDto;
import br.gov.rj.pcapacitacao.model.entity.AvaliacaoCursoEntity;
import org.springframework.data.domain.Limit;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.gov.rj.pcapacitacao.model.entity.AvaliacaoCursoEntity;

import java.util.List;
import java.util.Optional;


@Repository
public interface AvaliacaoCursoRepository extends JpaRepository<AvaliacaoCursoEntity, Long> {

    @Query("""
            select new br.gov.rj.pcapacitacao.model.dto.inscricao.AvaliacaoCursoRespDto(
                   a.id,
                   o.id,
                   a.nome,
                   o.valorNota,
                   a.numeroTentativas,
                   a.quantidadeTempoFinalizarAvaliacao)
            from AvaliacaoEntity a
            left outer join AvaliacaoCursoEntity o
                    on a.id = o.avaliacao.id and o.inscricaoCurso.id = ?1
            where a.modulo.id = ?2
        """)
    List<AvaliacaoCursoRespDto> findByInscricaoModulo(Long idInscricao, Long idModulo);

    Optional<AvaliacaoCursoEntity> findByInscricaoCursoIdAndAvaliacaoId(Long inscricaoCursoId, Long avaliacaoId);

    List<AvaliacaoCursoEntity> findByInscricaoCursoIdAndAvaliacaoId(Long inscricaoCursoId, Long avaliacaoId, Sort sort, Limit limit);

    List<AvaliacaoCursoEntity> findByInscricaoCursoId(Long inscricaoCursoId);

    Long id(Long id);
}

