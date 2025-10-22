package br.gov.rj.pcapacitacao.config.security;

import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.gov.rj.pcapacitacao.config.props.KeycloakProperties;
import lombok.Data;

@Data
@Configuration
public class KeycloakConfiguration {

	@Autowired(required = true)
	private final KeycloakProperties props;

	@Bean
	protected Keycloak keycloak() {
		return KeycloakBuilder.builder().grantType(OAuth2Constants.PASSWORD).realm(props.getRealm())
				.clientId("admin-cli").username(props.getUsername()).password(props.getPassword())
				.serverUrl(props.getHost()).build();
	}
}
