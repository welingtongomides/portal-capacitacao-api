package br.gov.rj.pcapacitacao.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.AulaConteudoEntity;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoAulaEnum;


@Repository
public interface AulaConteudoRepository extends JpaRepository<AulaConteudoEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    @Query("""
                select o.id, o.aula.id, o.tipoConteudoAula, o.arquivo.id, o.arquivo.nome
                from AulaConteudoEntity o
                where o.aula.id = 1
            """)
    List<Object[]> findItensByAula(Long id);

    @Query("""
            select ac
            from AulaConteudoEntity ac
            join fetch ac.arquivo
            where ac.aula.id in :idsAulas and ac.tipoConteudoAula = :tipoConteudo
            """)
    List<AulaConteudoEntity> buscarConteudosPorAulasEtipoMaterialApoio(List<Long> idsAulas, TipoConteudoAulaEnum tipoConteudo);

}
