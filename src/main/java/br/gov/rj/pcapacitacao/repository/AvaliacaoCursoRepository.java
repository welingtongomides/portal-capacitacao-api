package br.gov.rj.pcapacitacao.repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.AvaliacaoCursoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface AvaliacaoCursoRepository extends JpaRepository<AvaliacaoCursoEntity, Long> {

    @Query(value = "select a.id_avaliacao, a.nm_avaliacao, a.QT_TENTATIVAS, ac.id_avaliacao_curso\n" +
            " from TB_AVALIACAO a\n" +
            " inner join TB_MODULO m on m.ID_MODULO = a.ID_MODULO\n" +
            " left outer join rl_avaliacao_curso ac on ac.ID_AVALIACAO = a.ID_AVALIACAO and ac.ID_INSCRICAO_CURSO = ?1\n" +
            " where a.ID_MODULO = ?2", nativeQuery = true)
    List<Object[]> findByInscricaoModulo(Long idInscricao, Long idModulo);
}
