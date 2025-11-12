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
@Dominio(codigo = "sigla", descricao = "nome")
public enum UnidadeFederativaEnum implements BaseEnum, Serializable {
	ACRE("AC", "Acre"),
	ALAGOAS("AL", "Alagoas"),
	AMAPA("AP", "Amapá"),
	AMAZONAS("AM", "Amazonas"),
	BAHIA("BA", "Bahia"),
	CEARA("CE", "Ceará"),
	DISTRITO_FEDERAL("DF", "Distrito Federal"),
	ESPIRITO_SANTO("ES", "Espírito Santo"),
	GOIAS("GO", "Goiás"),
	MARANHAO("MA", "Maranhão"),
	MATO_GROSSO("MT", "Mato Grosso"),
	MATO_GROSSO_DO_SUL("MS", "Mato Grosso do Sul"),
	MINAS_GERAIS("MG", "Minas Gerais"),
	PARA("PA", "Pará"),
	PARAIBA("PB", "Paraíba"),
	PARANA("PR", "Paraná"),
	PERNAMBUCO("PE", "Pernambuco"),
	PIAUI("PI", "Piauí"),
	RIO_DE_JANEIRO("RJ", "Rio de Janeiro"),
	RIO_GRANDE_DO_NORTE("RN", "Rio Grande do Norte"),
	RIO_GRANDE_DO_SUL("RS", "Rio Grande do Sul"),
	RONDONIA("RO", "Rondônia"),
	RORAIMA("RR", "Roraima"),
	SANTA_CATARINA("SC", "Santa Catarina"),
	SAO_PAULO("SP", "São Paulo"),
	SERGIPE("SE", "Sergipe"),
	TOCANTINS("TO", "Tocantins");
 
	private final String sigla;
	private final String nome;
 
	@JsonCreator
	public static UnidadeFederativaEnum forValue(final String value) {
		if (value == null) {
			return null;
		}
		try {
			Optional<UnidadeFederativaEnum> enumValue = findBySigla(value.toUpperCase());
			if (enumValue.isPresent()) {
				return enumValue.get();
			}
		} catch (Exception e) {
			throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO);
		}
		return null;
	}
 
	public static Optional<UnidadeFederativaEnum> findBySigla(final String sigla) {
		return stream().filter(e -> e.getSigla().equalsIgnoreCase(sigla)).findFirst();
	}
 
	public static Stream<UnidadeFederativaEnum> stream() {
		return Stream.of(UnidadeFederativaEnum.values());
	}
 
	private UnidadeFederativaEnum(String sigla, String nome) {
		this.sigla = sigla;
		this.nome = nome;
	}
 
	public String getSigla() {
		return sigla;
	}
 
	public String getNome() {
		return nome;
	}
	
	@JsonValue
    public DominioDto getDominio() {
        return new DominioDto(this.name(), this.getSigla(), this.getNome());
    }
	
}