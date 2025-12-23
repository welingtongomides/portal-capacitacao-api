package br.gov.rj.pcapacitacao.model.dto.inscricao;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class InscricaoItemListRespDto {
    private Long id;
    private Long idTurma;
    private Long andamento;
    private Integer statusInscricao;
    private Long idCurso;
    private String tituloCurso;
    private Long cargaHoraria;
    private Integer tipoInscricao;
    private Integer modalidade;
    private Integer statusCurso;
    private String descricao;
    private Integer prazoConclusao;
    private byte[] imagem;
    private String nomeConta;
    private String email;
    private String cargo;
    private String cpf;
    private LocalDate dataInicioTurma;
    private LocalDate dataFimTurma;
    private Double progresso;
}
