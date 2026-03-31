package br.gov.rj.pcapacitacao.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

import br.gov.rj.pcapacitacao.model.dto.painel.InscritosRespDto;
import br.gov.rj.pcapacitacao.service.utils.StringUtil;
import org.springframework.stereotype.Service;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.model.dto.inscricao.AvaliacaoAnoItemDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.PainelAvaliacaoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.painel.PainelAdmDto;
import br.gov.rj.pcapacitacao.model.dto.painel.PainelFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.painel.TotalInscricaoDto;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import br.gov.rj.pcapacitacao.model.mapper.PainelMapper;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class PainelService {
    private PainelMapper mapper;
    private InscricaoCursoRepository inscricaoCursoRepository;
    private InscricaoService inscricaoService;

    public PainelAdmDto obterInscricoesPainel(PainelFiltroDto filtro) {
        PainelAdmDto painelAdmDto = new PainelAdmDto();
        DynamicParameters parameters;
        TotalInscricaoDto inscricoes;
        Integer count;
        String TOTAL_INSCRITOS = "total-inscritos";

        painelAdmDto.setTotalInscricao(new ArrayList<>());

        // total de inscritos
        parameters = inscricaoService.getParametros(filtro);
        parameters = parameters.append("anoInscricao", filtro.getAno());
        count = mapper.toInteger(inscricaoCursoRepository.findOneNative(TOTAL_INSCRITOS, parameters));
        inscricoes = new TotalInscricaoDto("inscritos", count);
        painelAdmDto.getTotalInscricao().add(inscricoes);

        // total de cursos concluídos
        parameters = inscricaoService.getParametros(filtro);
        parameters = parameters.append("anoConclusao", filtro.getAno());
        parameters = parameters.append("andamento", StatusAndamentoCursoEnum.CONCLUIDO.getCodigo());
        count = mapper.toInteger(inscricaoCursoRepository.findOneNative(TOTAL_INSCRITOS, parameters));
        inscricoes = new TotalInscricaoDto("concluidos", count);
        painelAdmDto.getTotalInscricao().add(inscricoes);

        // total de abandonos
        parameters = inscricaoService.getParametros(filtro);
        parameters = parameters.append("andamento", StatusAndamentoCursoEnum.ABANDONO.getCodigo());
        parameters = parameters.append("anoAbandono", filtro.getAno());
        count = mapper.toInteger(inscricaoCursoRepository.findOneNative(TOTAL_INSCRITOS, parameters));
        inscricoes = new TotalInscricaoDto("abandonos", count);
        painelAdmDto.getTotalInscricao().add(inscricoes);

        // total de cancelados
        parameters = inscricaoService.getParametros(filtro);
        parameters = parameters.append("andamento", StatusAndamentoCursoEnum.CANCELADO.getCodigo());
        parameters = parameters.append("anoCancelamento", filtro.getAno());
        count = mapper.toInteger(inscricaoCursoRepository.findOneNative(TOTAL_INSCRITOS, parameters));
        inscricoes = new TotalInscricaoDto("cancelados", count);
        painelAdmDto.getTotalInscricao().add(inscricoes);

        return painelAdmDto;
    }

    /**
     * Recupera lista de avaliações do ano baseado em um filtro
     */
    public List<AvaliacaoAnoItemDto> pesquisarAvaliacoesAno(PainelAvaliacaoFiltroDto dto) {
        DynamicParameters parameters = DynamicParameters.get();

        Map<Integer, AvaliacaoAnoItemDto> mapa = new HashMap<>();
        for (int i = 1; i <= 12; i++) {
            mapa.put(Integer.valueOf(i), new AvaliacaoAnoItemDto(i, new BigDecimal(0)));
        }

        parameters.append("ano", dto.getAno());
        parameters.append("conta", dto.getConta());
        parameters.append("curso", dto.getCurso());
        parameters.append("idInstrutor", dto.getIdInstrutor());

        List<AvaliacaoAnoItemDto> itens = mapper.toAvaliacaoItemList(inscricaoCursoRepository.findNative("total-avaliacao-list", parameters));
        for (AvaliacaoAnoItemDto item : itens) {
            mapa.put(item.getNumeroMes(), item);
        }

        return new ArrayList<>(mapa.values());
    }

    public Integer obterMenorDataInscricao() {
        LocalDate dtInscricao = inscricaoCursoRepository.obterMenorDataInscricao();
        if (dtInscricao == null) {
            return LocalDate.now().getYear();
        }
        return dtInscricao.getYear();
    }

    public List<InscritosRespDto> obterDadosPainel() {
        DynamicParameters parameters = DynamicParameters.get();
        List<InscritosRespDto> itens = mapper.toInscritosGeral(inscricaoCursoRepository.findNative("inscricao-geral-list", parameters));
        for (InscritosRespDto item : itens) {
            item.setCpf(StringUtil.mascararCpf(item.getCpf()));
        }
        return itens;

    }
}
