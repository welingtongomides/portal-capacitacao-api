package br.gov.rj.pcapacitacao.model.dto.perfil;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FuncionalidadeDto {

    private String chave;
    private String nome;
    
    private List<PermissaoDto> permissoes;
}