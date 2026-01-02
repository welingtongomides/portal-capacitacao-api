package br.gov.rj.pcapacitacao.repository;

import java.util.List;
import java.util.Optional;

import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemListRespDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.AvisoEntity;

@Repository
public interface AvisoRepository extends JpaRepository<AvisoEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    List<AvisoEntity> findByTitulo(String dsTitulo);

    @Query(value = "SELECT max(t.ordem) FROM AvisoEntity t")
    Optional<Long> maxOrdem();

    @Query("""
            select new br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemListRespDto(
                o.id,
                o.titulo,
                o.descricao,
                a.id,
                a.nome)
            from AvisoEntity o
            left outer join AvisoArquivoEntity aa on aa.aviso.id = o.id
            left outer join ArquivoEntity a on a.id = aa.arquivo.id
            where o.publicado = true
            order by o.dataPublicacao desc
        """)
    List<AvisoItemListRespDto> findAvisoList();
}
