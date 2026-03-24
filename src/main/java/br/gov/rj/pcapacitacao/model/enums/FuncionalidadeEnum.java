package br.gov.rj.pcapacitacao.model.enums;

import java.io.Serializable;
import java.util.Optional;
import java.util.stream.Stream;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import br.gov.rj.pcapacitacao.config.annotations.Dominio;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.DominioException;
import br.gov.rj.pcapacitacao.model.dto.dominio.DominioDto;

@JsonSerialize
@JsonDeserialize
@Dominio
public enum FuncionalidadeEnum implements  BaseEnum, Serializable {
    
	CURSOS("cursos","Cursos"),
	CERTIFICADOS("certificados","Certificados"),
	TIPOLOGIA_TRILHAS_DE_APRENDIZAGEM("tipologia_trilhas_de_aprendizagem","Tipologia de trilhas de aprendizagem"),
	TRILHAS_DE_APRENDIZAGEM("trilhas_de_aprendizagem","Trilhas de aprendizagem"),
	QUEM_SOMOS("quem_somos","Quem somos"),
	PARAMETROS("parametros","Configurações e parâmetros"),
	PERGUNTAS_FREQUENTES("perguntas_frequentes","Perguntas frequentes"),
	GERENCIAR_CONTA("gerenciar_conta","Gerenciar conta"),
	PERFIL("perfil","Perfil"),
	MODERACAO_PERFIL("moderacao_perfil","Moderação de perfil"),
	PAINEL_ADMINISTRATIVO("painel_admin","Painel Administrativo"),
	AVISOS("avisos","Avisos");
	
    private String codigo;
    private String descricao;

    @JsonCreator
    public static FuncionalidadeEnum forValue(final String value) {
        if (value == null) {
            return null;
        }
        try {
            Optional<FuncionalidadeEnum> enumValue = findByCodigo(value.toUpperCase());
            if (enumValue.isPresent()) {
                return enumValue.get();
            }
        } catch (Exception e) {
            throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO);
        }
        return null;
    }

    public static Optional<FuncionalidadeEnum> findByCodigo(final String codigo) {
        return stream().filter(e -> e.getCodigo().equalsIgnoreCase(codigo)).findFirst();
    }
    
    public static Optional<FuncionalidadeEnum> startWith(final String codigo) {
        return stream().filter(e -> e.getCodigo().toUpperCase().startsWith(codigo.toUpperCase())).findFirst();
    }


    public static Stream<FuncionalidadeEnum> stream() {
        return Stream.of(FuncionalidadeEnum.values());
    }

    private FuncionalidadeEnum(String codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    @JsonValue
    public DominioDto getDominio() {
        return new DominioDto(this.name(), this.getCodigo(), this.getDescricao());
    }
}
