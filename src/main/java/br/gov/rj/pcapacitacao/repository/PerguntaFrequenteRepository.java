package br.gov.rj.pcapacitacao.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.devsuite.spring.dynamicquery.repository.DynamicNativeQueryRepository;
import br.com.devsuite.spring.dynamicquery.repository.DynamicQueryRepository;
import br.gov.rj.pcapacitacao.model.entity.PerguntaFrequenteEntity;

@Repository
public interface PerguntaFrequenteRepository extends JpaRepository<PerguntaFrequenteEntity, Long>, DynamicQueryRepository, DynamicNativeQueryRepository {
    List<PerguntaFrequenteEntity> findByPergunta(String pergunta);

    @Query(value = "SELECT max(t.ordem) FROM PerguntaFrequenteEntity t")
    Optional<Long> maxOrdem();
}
