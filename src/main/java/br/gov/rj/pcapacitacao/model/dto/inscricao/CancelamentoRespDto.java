package br.gov.rj.pcapacitacao.model.dto.inscricao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CancelamentoRespDto {
    private Long id;
    private String tituloCurso;
    private String nome;
    private String cpf;
    private Integer motivoCancelamento;
    private String descricaoCancelamento;
    private LocalDate dataCancelamento;
}
