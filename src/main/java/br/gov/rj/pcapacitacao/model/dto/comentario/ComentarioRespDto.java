package br.gov.rj.pcapacitacao.model.dto.comentario;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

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
