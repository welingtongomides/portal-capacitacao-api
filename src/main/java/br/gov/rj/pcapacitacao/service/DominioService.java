package br.gov.rj.pcapacitacao.service;

import static java.util.Objects.nonNull;

import java.beans.PropertyDescriptor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.reflections.Reflections;
import org.springframework.beans.BeanUtils;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

import br.gov.rj.pcapacitacao.config.annotations.Dominio;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.dominio.DominioDto;
import br.gov.rj.pcapacitacao.model.enums.BaseEnum;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class DominioService {

	@Cacheable(cacheNames = "dominios")
	public List<String> listarTodosDominios() {

		final Set<Class<?>> annotatedEnums = getEnums();

		List<String> dominios = new ArrayList<>();

		for (Class<?> clazz : annotatedEnums) {
			dominios.add(formatarNomeDominio(clazz.getSimpleName()));
		}
	return  dominios.stream().sorted().toList();
	}

	@Cacheable(cacheNames = "dominios", key = "#chave")
	public List<DominioDto> getDominioPorChave(String chave) throws RecursoNaoEncontradoException {

		final Set<Class<?>> annotatedEnums = getEnums();

		final Class<?> enumClass = annotatedEnums.stream()
				.filter(clazz -> formatarNomeDominio(clazz.getSimpleName()).equals(chave)).findFirst().orElseThrow(
						() -> new RecursoNaoEncontradoException(MessageKeyEnum.ENTITY_NOTFOUND, "CHAVE: " + chave));

		if (!enumClass.isEnum())
			throw new IllegalArgumentException("A classe " + enumClass.getName() + " não é um enum.");

		final Dominio dominioAnnotation = enumClass.getAnnotation(Dominio.class);
		final String idProperty = getIdProperty(dominioAnnotation);
		final String descricaoProperty = getDescricaoProperty(dominioAnnotation);

		List<DominioDto> dominios=	 Arrays.stream(enumClass.getEnumConstants()).map(enumConst -> (Enum<?>) enumConst)
				.filter(enumConst -> !(enumConst instanceof BaseEnum) || ((BaseEnum) enumConst).filtrar())
				.map(enumConst -> {
					final DominioDto response = new DominioDto();
					response.setChave(enumConst.name());
					response.setCodigo(extractId(enumClass, enumConst, idProperty));
					String descricao = nonNull(descricaoProperty)
							? extractDescricao(enumClass, enumConst, descricaoProperty)
							: enumConst.name();
					response.setDescricao(descricao);
					return response;
				}).collect(Collectors.toList());
		
		
		dominios.sort(Comparator.comparing(DominioDto::getDescricao));
		
		return dominios;

	}

	@Cacheable(cacheNames = "dominios", key="{chave, #codigo}")
	public DominioDto getDominioPorCodigo(String chave, String codigo) throws RecursoNaoEncontradoException {
		List<DominioDto> dominios = getDominioPorChave(chave);
		return dominios.stream()
				.filter(d -> d.getCodigo() != null && StringUtils.equals(codigo, d.getCodigo().toString())).findFirst()
				.orElseThrow(() -> new RecursoNaoEncontradoException(MessageKeyEnum.ENTITY_NOTFOUND,
						"CHAVE: " + chave + " - VALOR: " + codigo));
	}

	
	private String getIdProperty(final Dominio dominioAnnotation) {
		return (nonNull(dominioAnnotation) && StringUtils.isNotBlank(dominioAnnotation.codigo()))
				? dominioAnnotation.codigo()
				: null;
	}

	private String getDescricaoProperty(final Dominio dominioAnnotation) {
		return (nonNull(dominioAnnotation) && StringUtils.isNotBlank(dominioAnnotation.descricao()))
				? dominioAnnotation.descricao()
				: null;
	}

	private Object extractId(final Class<?> enumClass, final Enum<?> enumConst, final String idProperty) {
		if (nonNull(idProperty)) {
			try {
				final PropertyDescriptor pd = BeanUtils.getPropertyDescriptor(enumClass, idProperty);
				if (nonNull(pd.getReadMethod())) {
					final Object value = pd.getReadMethod().invoke(enumConst);
					if (nonNull(value)) {
						return value;
					}
				}
			} catch (Exception e) {
				log.error("Erro ao extrair o codigo do enum: {}", enumConst, e);
			}
		}
		return enumConst.name();
	}

	private String extractDescricao(final Class<?> enumClass, final Enum<?> enumConst, final String nomeProperty) {
		try {
			final PropertyDescriptor pd = BeanUtils.getPropertyDescriptor(enumClass, nomeProperty);
			if (nonNull(pd.getReadMethod())) {
				final Object value = pd.getReadMethod().invoke(enumConst);
				if (nonNull(value)) {
					return value.toString();
				}
			}
		} catch (Exception e) {
			log.error("Erro ao extrair a descrição do enum: {}", enumConst, e);
		}
		return enumConst.name();
	}

	private Set<Class<?>> getEnums() {
		final Reflections reflections = new Reflections("br.gov.rj.pcapacitacao.model.enums");
		return reflections.getTypesAnnotatedWith(Dominio.class).stream().filter(Class::isEnum)
				.collect(Collectors.toSet());
	}

	public String formatarNomeDominio(String nome) {
		nome = nome.replace("Enum", "");

		StringBuffer sbNome = new StringBuffer();

		for (String part : nome.split("(?=[A-Z])")) {
			if (sbNome.length() > 0) {
				sbNome.append("_");
			}
			sbNome.append(part.toUpperCase());
		}

		return sbNome.toString();
	}
}
