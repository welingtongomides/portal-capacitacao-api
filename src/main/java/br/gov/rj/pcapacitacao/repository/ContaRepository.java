package br.gov.rj.pcapacitacao.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import br.gov.rj.pcapacitacao.model.entity.ContaPerfilEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;



@Repository
public interface ContaRepository extends JpaRepository<ContaEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
	
	@Query(value = "SELECT CASE WHEN (COUNT(1) > 0) THEN true ELSE false END  FROM ContaEntity c WHERE c.cpf = :cpf ")
	Boolean cpfJaCadastradado(@Param(value = "cpf") String cpf);

	@Query(value = "SELECT CASE WHEN (COUNT(1) > 0) THEN true ELSE false END  FROM ContaEntity c WHERE c.emailUsuario = :emailUsuario ")
	Boolean emailJaCadastradado(@Param(value = "emailUsuario") String emailUsuario);
	
	Optional<ContaEntity> findByCpf(@Param(value = "cpf") String cpf);
	
	@Query("select c from ContaEntity c where c.nomeUsuario like %:nomeUsuario%")
	List<ContaEntity> consultarContaPorNomeUsuario(@Param(value = "nomeUsuario") String nomeUsuario);

	@Query( " SELECT c FROM ContaEntity c " +
			" INNER JOIN  ContaPerfilEntity tcp " +
			" ON tcp.conta.id = c.id " +
			" WHERE tcp.idKeyCloak IN (:idPerfisKeyCloak)" +
			" ")
	List<ContaEntity> findContasComPerfisKeycloak(@Param(value = "idPerfisKeyCloak") List<String> idPerfisKeyCloak);

}
