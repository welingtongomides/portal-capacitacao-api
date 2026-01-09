package br.gov.rj.pcapacitacao.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemDto;
import br.gov.rj.pcapacitacao.model.entity.TrilhaAprendizagemEntity;

@Repository
public interface TrilhaAprendizagemRepository extends JpaRepository<TrilhaAprendizagemEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    List<TrilhaAprendizagemEntity> findByTitulo(String dsTitulo);

    @Query(value = "SELECT max(t.ordenacao) FROM TrilhaAprendizagemEntity t")
    Optional<Long> maxOrdem();

    @Query(value = "select count(*) from rl_trilha_aprendiz_tipologia where id_tipologia_curso = ?1",  nativeQuery = true)
    long obterQtdTrilhasByTipologia(Long tipologia);
    
	@Query("""
			    select new br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemDto(
			        t.id,
			        t.titulo
			    )
			    from TrilhaAprendizagemEntity t
			    where :publicado is null or t.publicado = :publicado
			    order by t.titulo asc
			    
			""")
	List<TrilhaAprendizagemDto> listarTrilhaAprendizagem(@Param(value = "publicado") Boolean publicado);
    
}

