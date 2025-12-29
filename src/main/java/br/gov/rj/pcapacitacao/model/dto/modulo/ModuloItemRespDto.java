package br.gov.rj.pcapacitacao.model.dto.modulo;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ModuloItemRespDto {
    private Long id;
    private String tituloModulo;
    private Integer quantAula;
}
