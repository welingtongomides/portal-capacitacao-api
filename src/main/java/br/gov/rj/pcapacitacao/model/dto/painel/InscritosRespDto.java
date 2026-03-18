package br.gov.rj.pcapacitacao.model.dto.painel;

import br.gov.rj.pcapacitacao.model.enums.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class InscritosRespDto {
    private String nomeConta;
    private String cpf;
    private String email;
    private String cidade;
    private String pais;
    private String genero;
    private LocalDate dataNascimento;
    private String escolaridade;
    private String vinculo;
    private String esfera;
    private String poder;
    private String orgao;
    private String ufOrgao;
    private Boolean possuiFuncaoComissionada;
    private String funcaoComissionada;
    private String nomeCurso;
    private String nomeTrilha;
    private String turma;
    private String andamento;
    private LocalDate dataInicio;
    private LocalDate dataConclusao;
}
