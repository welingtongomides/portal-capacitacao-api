package br.gov.rj.pcapacitacao;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.logging.Logger;

import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

import lombok.extern.log4j.Log4j2;

@Configuration
@EnableScheduling
@SpringBootApplication
@ComponentScan(basePackages = { "br.gov.rj.pcapacitacao", "br.com.devsuite.spring.dynamicquery" })
@ComponentScan(basePackages = { "br.gov.rj.pcapacitacao.model.entity" })
@EnableJpaRepositories(basePackages = { "br.gov.rj.pcapacitacao.repository",
		"br.com.devsuite.spring.dynamicquery.repository" })
@Log4j2
public class PortalCapacitacaoApiApplication {

	
    public static void main(String[] args) {
        ConfigurableApplicationContext ctx = SpringApplication.run(PortalCapacitacaoApiApplication.class, args);
        try {
            // init
            Environment env = ctx.getEnvironment();

            log .info(
                    "\n\n *** \n\n" 
                            + "\tPortal de Capaticação Back iniciada com sucesso!\n" 
                    		+ "\tDisponivel nos enderecos:\n"
                            + "\tLocal: http://{}:{}\n" 
                    		+ "\tExterno: http://{}:{}\n" 
                            + "\tSwagger Url: http://{}:{}\n"
                            + "\n *** \n\n",
              

                    InetAddress.getLoopbackAddress().getHostAddress(), env.getProperty("server.port"),
                    InetAddress.getLocalHost().getHostAddress(), env.getProperty("server.port"),
                    InetAddress.getLocalHost().getHostAddress(),
                    env.getProperty("server.port") +
                    
							(env.getProperty("server.servlet.context-path") != null
									&& !env.getProperty("server.servlet.context-path").equals("/")
											? env.getProperty("server.servlet.context-path")
											: "")
							+
        
                    "/swagger-ui/index.html");

        } catch (UnknownHostException e) {
        	log .error("Falha ao executar aplicacao: {}", e);
            ctx.close();
        }
    }

}
