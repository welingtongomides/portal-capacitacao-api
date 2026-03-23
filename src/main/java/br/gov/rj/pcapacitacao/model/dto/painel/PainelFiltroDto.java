package br.gov.rj.pcapacitacao.model.dto.painel;

import java.time.LocalDate;

import br.gov.rj.pcapacitacao.model.enums.MotivoCancelamentoEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PainelFiltroDto {
    private Long curso;
    private Long trilha;
    private Long conta;
    private Long idInstrutor;
    private Integer idade;
    private Integer cargaHoraria;
    private Integer genero;
    private String orgao;
    private Integer esfera;
    private Integer poder;
    private String uf;
    private Integer tempoRealizacao;
    private String nomeUsuario;
    private String cpf;
    private String email;
    private String cidade;
    private String codigoPais;
    private Integer sexo;
    private Integer escolaridade;
    private Integer vinculo;
    private String ocupaFuncaoComissionada;
    private String funcaoComissionada;
    private LocalDate dataInicioCurso;
    private LocalDate dataFimCurso;
    private MotivoCancelamentoEnum motivoCancelamento;
    private Integer pageNumber;
    private Integer pageSize;
    private Integer ano;
    private Integer andamento;
    private Integer statusTurma;
}
