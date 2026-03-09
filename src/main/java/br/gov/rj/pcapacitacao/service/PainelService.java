package br.gov.rj.pcapacitacao.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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


    public PainelAdmDto obterInscricoesPainel(PainelFiltroDto filtro) {
        PainelAdmDto painelAdmDto = new PainelAdmDto();
        DynamicParameters parameters = getParametros(filtro);
        TotalInscricaoDto inscricoes;
        Integer count;

        painelAdmDto.setTotalInscricao(new ArrayList<>());

        // total de inscritos
        count = mapper.toInteger(inscricaoCursoRepository.findOneNative("total-inscritos", parameters));
        inscricoes = new TotalInscricaoDto("inscritos", count);
        painelAdmDto.getTotalInscricao().add(inscricoes);

        // total de cursos concluídos
        parameters = getParametros(filtro);
        parameters = parameters.append("status", StatusAndamentoCursoEnum.CONCLUIDO.getCodigo());
        count = mapper.toInteger(inscricaoCursoRepository.findOneNative("total-inscritos", parameters));
        inscricoes = new TotalInscricaoDto("concluidos", count);
        painelAdmDto.getTotalInscricao().add(inscricoes);

        // total de abandonos
        parameters = getParametros(filtro);
        parameters = parameters.append("status", StatusAndamentoCursoEnum.ABANDONO.getCodigo());
        count = mapper.toInteger(inscricaoCursoRepository.findOneNative("total-inscritos", parameters));
        inscricoes = new TotalInscricaoDto("abandonos", count);
        painelAdmDto.getTotalInscricao().add(inscricoes);

        // total de cancelados
        parameters = getParametros(filtro);
        parameters = parameters.append("status", StatusAndamentoCursoEnum.CANCELADO.getCodigo());
        count = mapper.toInteger(inscricaoCursoRepository.findOneNative("total-inscritos", parameters));
        inscricoes = new TotalInscricaoDto("cancelados", count);
        painelAdmDto.getTotalInscricao().add(inscricoes);

        return painelAdmDto;
    }

    private DynamicParameters getParametros(PainelFiltroDto filtro) {
        DynamicParameters parameters = DynamicParameters.get();

        parameters.append("curso", filtro.getCurso());
        parameters.append("trilha", filtro.getTrilha());
        parameters.append("conta", filtro.getConta());
        parameters.append("idade", filtro.getIdade());
        parameters.append("genero", filtro.getGenero());
        parameters.appendLike("orgao", filtro.getOrgao() == null ? null : filtro.getOrgao().toUpperCase());
        parameters.append("esfera", filtro.getEsfera());
        parameters.append("poder", filtro.getPoder());
        parameters.append("uf", filtro.getUf());
        parameters.append("tempoRealizacao", filtro.getTempoRealizacao());
        parameters.append("status", filtro.getStatus());
        parameters.appendLike("nomeUsuario", filtro.getNomeUsuario() == null ? null : filtro.getNomeUsuario().toUpperCase());
        parameters.append("cpf", filtro.getCpf());
        parameters.append("email", filtro.getEmail());
        parameters.appendLike("cidade", filtro.getCidade() == null ? null : filtro.getCidade().toUpperCase());
        parameters.append("codigoPais", filtro.getCodigoPais());
        parameters.append("sexo", filtro.getSexo());
        parameters.append("escolaridade", filtro.getEscolaridade());
        parameters.append("vinculo", filtro.getVinculo());
        parameters.append("ocupaFuncaoComissionada", filtro.getOcupaFuncaoComissionada());
        parameters.appendLike("funcaoComissionada", filtro.getFuncaoComissionada() == null ? null : filtro.getFuncaoComissionada().toUpperCase());
        parameters.append("dataInicioCurso", filtro.getDataInicioCurso());
        parameters.append("dataFimCurso", filtro.getDataFimCurso());
        parameters.append("idInstrutor", filtro.getIdInstrutor());
        parameters.append("cargaHoraria", filtro.getCargaHoraria());

        return parameters;
    }


    /**
     * Recupera lista de avaliações do ano baseado em um filtro
     */
    public List<AvaliacaoAnoItemDto> pesquisarAvaliacoesAno(PainelAvaliacaoFiltroDto dto) {
        DynamicParameters parameters = DynamicParameters.get();

        Map<Integer, AvaliacaoAnoItemDto> mapa = new HashMap<>();
        for (int i = 1; i <= 12; i++) {
            mapa.put(Integer.valueOf(i), new AvaliacaoAnoItemDto(i, 0));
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
}
