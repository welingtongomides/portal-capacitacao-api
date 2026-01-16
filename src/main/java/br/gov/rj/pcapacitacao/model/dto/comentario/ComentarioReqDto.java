package br.gov.rj.pcapacitacao.model.dto.comentario;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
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
public class ComentarioReqDto {
    @NotNull
    private Long id;
    private String descricao;
    @NotEmpty
    private List<ComentarioNotaReqDto> notas;
}
