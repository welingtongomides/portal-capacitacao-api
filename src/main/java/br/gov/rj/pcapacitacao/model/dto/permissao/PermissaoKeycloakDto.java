package br.gov.rj.pcapacitacao.model.dto.permissao;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PermissaoKeycloakDto {

    private String id;
    private String nome;
    private String descricao;
}