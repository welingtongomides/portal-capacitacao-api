package br.gov.rj.pcapacitacao;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

@Configuration
@EnableScheduling
@SpringBootApplication
@ComponentScan(basePackages = { "br.gov.rj.pcapacitacao", "br.com.devsuite.spring.dynamicquery" })
@ComponentScan(basePackages = { "br.gov.rj.pcapacitacao.model.entity" })
@EnableJpaRepositories(basePackages = { "br.gov.rj.pcapacitacao.repository",
		"br.com.devsuite.spring.dynamicquery.repository" })
public class PortalCapacitacaoApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(PortalCapacitacaoApiApplication.class, args);
	}
}
