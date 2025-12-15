package br.gov.rj.pcapacitacao.model.dto.usuario;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioFilterDto {
    private String nome;
    private String cpf;
}
