package br.gov.rj.pcapacitacao.model.dto.comentario;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
