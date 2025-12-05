package br.gov.rj.pcapacitacao.model.dto.usuario;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PerfilDto {
	public static final String PERFIL_ADMINISTRADOR= "ADMINISTRADOR";
	
	public static final String PERFIL_ALUNO= "ALUNO";
	
	public static final String PERFIL_INSTRUTOR= "INSTRUTOR";

    private String id;
    private String nome;
}