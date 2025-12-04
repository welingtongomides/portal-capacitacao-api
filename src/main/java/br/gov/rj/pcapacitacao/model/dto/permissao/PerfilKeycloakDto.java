package br.gov.rj.pcapacitacao.model.dto.permissao;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PerfilKeycloakDto {

    private String id;
    private String nome;
    private List<PermissaoKeycloakDto> permissoes;
}