package br.gov.rj.pcapacitacao.service;

import java.io.InputStreamReader;
import java.io.Reader;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import org.springframework.util.FileCopyUtils;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Data
public class GeradorPDFService {

	@Value("${web.app-url}")
	private String appUrl;

	@Value("${web.app-context}")
	private String appContext;

	private final ResourceLoader resourceLoader;
	
	public String getEnderecoBase() {
	    return (appUrl + "/" + appContext).replaceAll("(?<!http:)/{2,}", "/");
	}

	public String getEnderecoValidacao(String enderecoValidacao) {
	    return getEnderecoBase() + enderecoValidacao;
	}
	
	public String getEnderecoValidacaoComNumeroControle(String enderecoValidacao, String numeroControle) {
	    return getEnderecoBase() + enderecoValidacao + "/" + numeroControle;
	}
	
	
	public String templateToString(String template) throws Exception {
    	Resource resource = resourceLoader.getResource("classpath:" + template);
        return resourceToString(resource);
    }
   
	public String gerarNumeroControle() {
		return UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase();
	}
	
	public String gerarNumeroControle(int tamanho) {
		return UUID.randomUUID().toString().replace("-", "").substring(0, tamanho).toUpperCase();
	}
	
    private static String resourceToString(Resource resource) throws Exception {
        Reader reader = new InputStreamReader(resource.getInputStream());
        return FileCopyUtils.copyToString(reader);
    }
    
}
