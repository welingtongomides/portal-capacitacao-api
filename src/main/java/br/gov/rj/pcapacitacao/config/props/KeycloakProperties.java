package br.gov.rj.pcapacitacao.config.props;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Configurações para interação com o H2O GPT definidas arquivo
 * {@code application.yml}.
 */
@Component
@ConfigurationProperties(prefix = "keycloak.integracao")
@Getter
@Setter
@ToString
public class KeycloakProperties {
	private String host;
	private String realm;
	private String username;
	private String password;
}
