package br.gov.rj.pcapacitacao.model.dto.comentario;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ComentarioRespDto {
    private Long id;
    private String descricao;
    private String nome;
    private String cpf;
    private String nomeCurso;
    private LocalDateTime dataAvaliacao;
    private BigDecimal valorNota;
    private List<ComentarioNotaRespDto> notas;
}
