package br.gov.rj.pcapacitacao.model.dto.usuario;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PermissaoDto {

    private String id;
    private String nome;
    private String descricao;
}