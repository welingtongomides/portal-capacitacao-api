package br.gov.rj.pcapacitacao.model.dto.inscricao;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class InscricaoItemListRespDto {
    private Long id;
    private Long idTurma;
    private Long andamento;
    private Integer statusInscricao;
    private BigDecimal avaliacao;
    private Long idCurso;
    private String tituloCurso;
    private Long cargaHoraria;
    private Integer tipoInscricao;
    private Integer modalidade;
    private Integer statusCurso;
    private String descricao;
    private Integer prazoConclusao;
    private Long idArquivo;
    private String nomeConta;
    private String email;
    private String cargo;
    private String cpf;
    private LocalDate dataInicioTurma;
    private LocalDate dataFimTurma;
    private LocalDate dataInscricao;
    private Integer progresso;
    private Boolean favoritado;
    private BigDecimal nota;
    private BigDecimal vlNotaFinal;
    private Boolean podeCancelar;
    private Boolean podeAvaliar;
    private Boolean podeGerarCertificado;
}
