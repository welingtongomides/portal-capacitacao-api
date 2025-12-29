package br.gov.rj.pcapacitacao.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.AulaEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;


@Repository
public interface AulaRepository extends JpaRepository<AulaEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    void deleteAllByModuloIn(List<ModuloEntity> moduloEntities);

    Page<AulaEntity> findAllByModuloId(Long idModulo, PageRequest pageable);

    @Query(value = "select a.id_aula, a.nm_titulo, ac.id_andamento_curso\n" +
            " from tb_aula a\n" +
            " inner join tb_modulo m on m.id_modulo = a.id_modulo\n" +
            " left outer join rl_andamento_curso ac on ac.id_aula = a.id_aula and ac.id_inscricao_curso = ?1\n" +
            " where m.id_modulo = ?2", nativeQuery = true)
    List<Object[]> findByInscricaoModulo(Long idInscricao, Long idModulo);
}
