package br.gov.rj.pcapacitacao.service;

import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;
import org.springframework.util.FileCopyUtils;
import org.xhtmlrenderer.pdf.ITextRenderer;

import br.gov.rj.pcapacitacao.PortalCapacitacaoApiApplication;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.certificado.CertificadoDto;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.ModuloRepository;
import freemarker.template.Configuration;
import freemarker.template.Template;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class CertificadoService {
    
	private final Configuration freemarkerConfig;
	private final ResourceLoader resourceLoader;
	private final InscricaoCursoRepository inscricaoCursoRepository;
	private final ModuloRepository moduloRepository;
	

	public static final String TEMPLATE_CERTIFICADO_FRENTE = "template/frente.html"; 
	public static final String TEMPLATE_CERTIFICADO_VERSO = "template/verso.html"; 
	
	public ByteArrayResource gerarCertificado(Long idInscricao) throws Exception {
        String templateHtmlFrente = templateToString(TEMPLATE_CERTIFICADO_FRENTE);
        String templateHtmlVerso = templateToString(TEMPLATE_CERTIFICADO_VERSO);

        CertificadoDto certificadoDto =  gerarCertificadoDto(idInscricao);
        Map<String, Object> model = new HashMap<>();
        model.put("certificado", certificadoDto);

        Template templateFrente = new Template("FrenteCertificado", templateHtmlFrente, freemarkerConfig);
        String conteudoHtmlFrente = FreeMarkerTemplateUtils.processTemplateIntoString(templateFrente, model);

        Template templateVerso = new Template("VersoCertificado", templateHtmlVerso, freemarkerConfig);
        String conteudoHtmlVerso = FreeMarkerTemplateUtils.processTemplateIntoString(templateVerso, model);
        
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            ITextRenderer renderer = new ITextRenderer();

            renderer.setDocumentFromString(conteudoHtmlFrente, null);
            renderer.layout();
            renderer.createPDF(outputStream, false); 

            renderer.setDocumentFromString(conteudoHtmlVerso, null);
            renderer.layout();
            renderer.writeNextDocument(); 

            renderer.finishPDF();
  
            return new ByteArrayResource(outputStream.toByteArray());
        }
    }  
  
	private CertificadoDto gerarCertificadoDto(Long idInscricao) throws ApplicationException {
		CertificadoDto certificadoDto = new CertificadoDto();

		InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(idInscricao).orElseThrow(() -> new NegocioException(MessageKeyEnum.MSG061));
		ContaEntity conta = inscricao.getConta(); 
		CursoEntity curso = inscricao.getTurma().getCurso();
		List<ModuloEntity> modulos = moduloRepository.buscarModulosPublicados(curso.getId());
		
		certificadoDto.setNomeUsuario(conta.getNomeUsuario());
		certificadoDto.setCargaHoraria(curso.getCargaHoraria());
		certificadoDto.setTituloCurso(curso.getTituloCurso());

		certificadoDto.setDataConclusao(inscricao.getDataConclusao());
		certificadoDto.setDataInicio(inscricao.getDataInicio());
		certificadoDto.setValorNotaFinal(inscricao.getValorNotaFinal());;
		
		if(modulos != null && !modulos.isEmpty()) {
			certificadoDto.setModulos(new ArrayList<String>());
			modulos.stream().forEach(modulo -> {
				certificadoDto.getModulos().add(modulo.getTitulo().toUpperCase());
			});
		}
		
		
		return certificadoDto;
	}

	 private String getEnderecoValidacao() throws ApplicationException {
	        ConfigurableApplicationContext ctx = SpringApplication.run(PortalCapacitacaoApiApplication.class, null);
	        Environment env = ctx.getEnvironment();
	        String enderecoValidacao;

	        try {
	            enderecoValidacao = String.format("%s:%s//%s%s", InetAddress.getLocalHost().getHostAddress(),
	                    env.getProperty("server.port"),
	                    (env.getProperty("server.servlet.context-path") != null
	                            && !env.getProperty("server.servlet.context-path").equals("/")
	                            ? env.getProperty("server.servlet.context-path")
	                            : ""),
	                    "/documento/validar");
	        } catch (Exception e) {
	            throw new ApplicationException("Falha ao gerar certificado");
	        }

	        return enderecoValidacao;
	    }

	
    private String templateToString(String template) throws Exception {

        ResourceLoader resourceLoader = new DefaultResourceLoader();
        Resource resource = resourceLoader.getResource(template);

        return resourceToString(resource);
    }
   
    private static String resourceToString(Resource resource) throws Exception {
        Reader reader = new InputStreamReader(resource.getInputStream());
        return FileCopyUtils.copyToString(reader);

    }
       
    public ByteArrayResource obter(Long id) {
        return null;
    } 
    
    public String validar(String controle) {
        String docInvalido = "Documento invalido";

        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findByNuControle(controle);
        if (inscricao == null) {
            return docInvalido;
        }

        return "Documento válido";
    }

}    
