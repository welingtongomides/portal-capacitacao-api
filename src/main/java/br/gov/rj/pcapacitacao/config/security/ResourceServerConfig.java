package br.gov.rj.pcapacitacao.config.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@EnableMethodSecurity(securedEnabled = true)
public class ResourceServerConfig {

	private final KeycloakJwtAuthenticationConverter keycloakJwtAuthenticationConverter;

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		http.csrf(AbstractHttpConfigurer::disable).cors((c) -> corsMappingConfigurer())

				.authorizeHttpRequests((authz) -> authz.requestMatchers(
						"/pub/**",
						"/actuator/**",
						"/conta/**",
						"/certificado/**",
						"/parametros/**",
						"/perfil/**",
						"/conta-perfil/**",
						"/usuario/**",
						"/dominio/**",
						"/perfis-keycloak/**",
						"/swagger-ui/**",
						"/v3/api-docs/**",
						"/catalogo-curso/**",
						"/tipologias/listar/**",
						"/arquivo/preview/**",
						"/turmas/curso/**",
						"/parametros/sigla/**"
						)
						.permitAll().anyRequest().authenticated())

				.oauth2ResourceServer((r) -> {
					r.jwt((jwt) -> {
						jwt.jwtAuthenticationConverter(keycloakJwtAuthenticationConverter);
					});
				})
				
				.sessionManagement(sessionMgt -> sessionMgt.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

		return http.build();
	}

	@Bean
	public WebMvcConfigurer corsMappingConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(final CorsRegistry registry) {
				registry.addMapping("/**").allowedOrigins("*")
						.allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS", "HEAD", "TRACE", "CONNECT")
						.maxAge(3600).allowedHeaders("*").exposedHeaders("*");
			}

		};
	}

}