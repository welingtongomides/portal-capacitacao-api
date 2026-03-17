package br.gov.rj.pcapacitacao.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;


@Repository
public interface ArquivoRepository extends JpaRepository<ArquivoEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

	/**
	 * A variavel :qtdDias é a quantidade de dias que o arquivo temporario pode ficar armazenado.
	 */
	@Modifying
	@Query(nativeQuery = true, value = """
    DELETE FROM PORTAL_CAPACITACAO.TB_ARQUIVO A
    WHERE A.FL_TEMPORARIO = 'S'
      AND A.DT_CADASTRO < :dataLimite

      AND NOT EXISTS (
          SELECT 1 FROM PORTAL_CAPACITACAO.RL_TRILHAAPRENDIZADO_ARQUIVO T
          WHERE T.ID_ARQUIVO = A.ID_ARQUIVO
      )

      AND NOT EXISTS (
          SELECT 1 FROM PORTAL_CAPACITACAO.TB_AULA_CONTEUDO AC
          WHERE AC.ID_ARQUIVO = A.ID_ARQUIVO
      )

      AND NOT EXISTS (
          SELECT 1 FROM PORTAL_CAPACITACAO.TB_CURSO C
          WHERE C.ID_ARQUIVO_IMAGEM_CAPA = A.ID_ARQUIVO
      )

      AND NOT EXISTS (
          SELECT 1 FROM PORTAL_CAPACITACAO.TB_MODULO_CONTEUDO MC
          WHERE MC.ID_ARQUIVO = A.ID_ARQUIVO
      )

      AND NOT EXISTS (
          SELECT 1 FROM PORTAL_CAPACITACAO.RL_AVISO_ARQUIVO AV
          WHERE AV.ID_ARQUIVO = A.ID_ARQUIVO
      )

      AND NOT EXISTS (
          SELECT 1 FROM PORTAL_CAPACITACAO.RL_QUEMSOMOS_BLOCO_ARQUIVO QB
          WHERE QB.ID_ARQUIVO = A.ID_ARQUIVO
      )

      AND NOT EXISTS (
          SELECT 1 FROM PORTAL_CAPACITACAO.TB_TRILHA_APRENDIZAGEM TA
          WHERE TA.ID_ARQUIVO = A.ID_ARQUIVO
      )
""")
	void deletaArquivosTemporarios(@Param("dataLimite") LocalDateTime dataLimite);
}
