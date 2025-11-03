package br.gov.rj.pcapacitacao.repository;

import br.gov.rj.pcapacitacao.model.entity.PerguntaFrequenteEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PerguntaFrequenteRepository extends JpaRepository<PerguntaFrequenteEntity, Long>, JpaSpecificationExecutor<PerguntaFrequenteEntity> {
    List<PerguntaFrequenteEntity> findByDsPergunta(String dsPergunta);
}
