package br.gov.rj.pcapacitacao.model.dto.perfil;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PerfilReqDto {
    private String id;
    
    @NotBlank
    private String nome;
    
    @NotNull
    List<String> permissoes;
}