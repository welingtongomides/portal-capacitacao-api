package br.gov.rj.pcapacitacao.model.dto.paginaaula;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaginaAulaReqDto {

    private Long id;

    @NotNull
    private Long idAula;

    @NotBlank
    private String titulo;
    private String descricao;
    @NotNull
    private Integer ordenacao;
    @NotNull
    private Boolean publicado;
    private Boolean apresentarNoMenu;
    private List<BlocoPaginaAulaReqDto> blocos;
}
