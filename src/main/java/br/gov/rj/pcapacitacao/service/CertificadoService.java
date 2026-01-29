package br.gov.rj.pcapacitacao.service;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;
import org.xhtmlrenderer.pdf.ITextRenderer;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.certificado.CertificadoDto;
import br.gov.rj.pcapacitacao.model.dto.curso.MeusCertificadosReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.parametros.ParametroRespDto;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import br.gov.rj.pcapacitacao.model.mapper.InscricaoCursoMapper;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.ModuloRepository;
import br.gov.rj.pcapacitacao.service.utils.GeradorQRCodeUtil;
import freemarker.template.Configuration;
import freemarker.template.Template;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Data
public class CertificadoService {
    
	private final Configuration freemarkerConfig;
	private final InscricaoCursoRepository inscricaoCursoRepository;
	private final ModuloRepository moduloRepository;
	private final ParametroService parametroService;
	private final GeradorPDFService geradorPDFService;
	private final InscricaoCursoMapper mapper;
	
	public static final String TEMPLATE_CERTIFICADO_FRENTE = "template/certificaoFrente.html"; 
	public static final String TEMPLATE_CERTIFICADO_VERSO = "template/certificaoVerso.html"; 
	public static final String ENDERECO_VALIDACAO= "/documento/validar"; 
	public static final String PARAMETRO_SUBSECRETARIO = "SUBSECRETARIO"; 
	public static final String PARAMETRO_SUPERITENDENTE = "SUPERITENDENTE"; 
	
	public ByteArrayResource gerarCertificado(Long idInscricao) throws Exception {
        String templateHtmlFrente = geradorPDFService.templateToString(TEMPLATE_CERTIFICADO_FRENTE);
        String templateHtmlVerso = geradorPDFService.templateToString(TEMPLATE_CERTIFICADO_VERSO);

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
		
		String numeroControle = geradorPDFService.gerarNumeroControle();
		String enderecoValidacao = geradorPDFService.getEnderecoValidacaoComNumeroControle(ENDERECO_VALIDACAO,numeroControle);
		String qrCode = GeradorQRCodeUtil.gerarQRCodeBase64(enderecoValidacao);
		certificadoDto.setQrCode(qrCode);
		certificadoDto.setNumeroControle(numeroControle);
		
		return certificadoDto;
	}
    
    public ByteArrayResource obter(Long id) {
        return null;
    } 
    
    private String obterNomeSubsecretario() {
    	ParametroRespDto  parametroRespDto = null;
    	try {
			parametroRespDto =  parametroService.obter(PARAMETRO_SUBSECRETARIO);
		} catch (NegocioException e) {
			return " ";
		}
    	return parametroRespDto.getValor().toUpperCase();
    }
    
    private String obterNomeSuperintendente() {
    	ParametroRespDto  parametroRespDto = null;
    	try {
			parametroRespDto =  parametroService.obter(PARAMETRO_SUPERITENDENTE);
		} catch (NegocioException e) {
			return " ";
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

    
    public List<InscricaoItemListRespDto> obterMeusCertificados(MeusCertificadosReqDto dto) {
        DynamicParameters parameters = DynamicParameters.get();

        parameters.append("idConta", dto.getIdConta());
        parameters.append("idCurso", dto.getIdCurso());

        List<InscricaoItemListRespDto> itens = mapper.toMapItemList(inscricaoCursoRepository.findNative("meus-certificados", parameters));

        return itens;
    }

    
}    
