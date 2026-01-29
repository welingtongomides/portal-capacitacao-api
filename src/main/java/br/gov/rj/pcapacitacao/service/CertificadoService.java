package br.gov.rj.pcapacitacao.service;

import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;
import org.springframework.util.FileCopyUtils;
import org.xhtmlrenderer.pdf.ITextRenderer;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.certificado.CertificadoDto;
import br.gov.rj.pcapacitacao.model.dto.parametros.ParametroRespDto;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.ModuloRepository;
import freemarker.template.Configuration;
import freemarker.template.Template;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Data
public class CertificadoService {
    
	@Value("${web.app-url}")
	private String appUrl;

	@Value("${web.app-context}")
	private String appContext;
	
	private final Configuration freemarkerConfig;
	private final ResourceLoader resourceLoader;
	private final InscricaoCursoRepository inscricaoCursoRepository;
	private final ModuloRepository moduloRepository;
	private final ParametroService parametroService;

	public static final String TEMPLATE_CERTIFICADO_FRENTE = "template/frente.html"; 
	public static final String TEMPLATE_CERTIFICADO_VERSO = "template/verso.html"; 
	public static final String PARAMETRO_SUBSECRETARIO = "SUBSECRETARIO"; 
	public static final String PARAMETRO_SUPERITENDENTE = "SUPERITENDENTE"; 
	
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
  
	private CertificadoDto gerarCertificadoDto(Long idInscricao) throws Exception {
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
		certificadoDto.setValorNotaFinal(inscricao.getValorNotaFinal());
		certificadoDto.setSubsecretario(obterNomeSubsecretario());
		certificadoDto.setSuperintendente(obterNomeSuperintendente());
		
		if(modulos != null && !modulos.isEmpty()) {
			certificadoDto.setModulos(new ArrayList<String>());
			modulos.stream().forEach(modulo -> {
				certificadoDto.getModulos().add(modulo.getTitulo().toUpperCase());
			});
		}
		
		String enderecoValidacao = getEnderecoValidacao();
		String numeroControle = gerarNumeroControle();
		String qrCode = gerarQRCodeBase64(enderecoValidacao+ "/" + numeroControle);
		certificadoDto.setQrCode(qrCode);
		certificadoDto.setNumeroControle(numeroControle);
		
		return certificadoDto;
	}
 
	private String gerarQRCodeBase64(String texto) throws Exception {
	    QRCodeWriter qrCodeWriter = new QRCodeWriter();
	    BitMatrix bitMatrix = qrCodeWriter.encode(texto, BarcodeFormat.QR_CODE, 200, 200);
	    
	    try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
	        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);
	        byte[] pngData = outputStream.toByteArray();
	        return "data:image/png;base64," + Base64.getEncoder().encodeToString(pngData);
	    }
	}
	
	private String gerarNumeroControle() {
	    return UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase();
	}
	
	private String getEnderecoValidacao() {
	    String base = (appUrl + "/" + appContext).replaceAll("(?<!http:)/{2,}", "/");
	    return base + "/documento/validar";
	}

    private String templateToString(String template) throws Exception {
    	Resource resource = resourceLoader.getResource("classpath:" + template);
        return resourceToString(resource);
    }
   
    private static String resourceToString(Resource resource) throws Exception {
        Reader reader = new InputStreamReader(resource.getInputStream());
        return FileCopyUtils.copyToString(reader);

    }
    public ByteArrayResource obter(Long id) {
        return null;
    } 
    
    //TODO: recuperar da tabela de parametros
    private String obterNomeSubsecretario() {
    	ParametroRespDto  parametroRespDto = null;
    	try {
			parametroRespDto =  parametroService.obter(PARAMETRO_SUBSECRETARIO);
		} catch (NegocioException e) {
			return "ALEXANDRE MENDES MEYOHAS";
		}
    	return parametroRespDto.getValor().toUpperCase();
    }
    
  //TODO: recuperar da tabela de parametros
    private String obterNomeSuperintendente() {
    	ParametroRespDto  parametroRespDto = null;
    	try {
			parametroRespDto =  parametroService.obter(PARAMETRO_SUPERITENDENTE);
		} catch (NegocioException e) {
			return "VIVIANE ALVES SIMÕES";
		}
    	return parametroRespDto.getValor().toUpperCase();
    	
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
