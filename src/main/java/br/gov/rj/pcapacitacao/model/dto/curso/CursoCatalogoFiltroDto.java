package br.gov.rj.pcapacitacao.model.dto.curso;


import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
public class CursoCatalogoFiltroDto {

    @NotNull
    private Integer pageNumber;
    @NotNull
    private Integer pageSize;
    private String textoLivre;
    private Integer tipologia;
    private Integer trilha;
    private Integer modalidade;
    private Integer tipoInscricao;
    private Integer cargaHoraria;
    private Long idConta;
    
}
