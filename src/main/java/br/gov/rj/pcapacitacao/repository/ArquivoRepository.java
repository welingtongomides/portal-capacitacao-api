package br.gov.rj.pcapacitacao.repository;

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
	
	@Modifying
	@Query(nativeQuery = true, value = "DELETE FROM PORTAL_CAPACITACAO.RL_QUEMSOMOS_BLOCO_ARQUIVO rl WHERE rl.ID_ARQUIVO = :idArquivo")
	void deleteReferenciaDocumento(@Param(value = "idArquivo") Long idArquivo);

	/**
	 * A variavel :qtdDias é a quantidade de dias que o arquivo temporario pode ficar armazenado.
	 */
	@Modifying
	@Query(nativeQuery = true, value = "DELETE FROM PORTAL_CAPACITACAO.TB_ARQUIVO WHERE FL_TEMPORARIO = 1 and DT_CADASTRO < (SYSDATE - :qtdDias)")
	void deletaArquivosTemporarios(Integer qtdDias);
	
}
