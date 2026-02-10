package br.gov.rj.pcapacitacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.CursoTipologiaEntity;

import java.util.List;

@Repository
public interface CursoTipologiaRepository extends JpaRepository<CursoTipologiaEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {

    List<CursoTipologiaEntity> findAllByTipologiaId(Long id);

}
