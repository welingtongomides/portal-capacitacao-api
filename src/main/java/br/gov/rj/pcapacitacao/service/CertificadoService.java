package br.gov.rj.pcapacitacao.service;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.PortalCapacitacaoApiApplication;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.certificado.CertificadoValidadoRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.MeusCertificadosReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoItemListRespDto;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import br.gov.rj.pcapacitacao.model.mapper.InscricaoCursoMapper;
import br.gov.rj.pcapacitacao.repository.ContaRepository;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.ModuloRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.net.InetAddress;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
@Data
public class CertificadoService {
    private InscricaoService inscricaoService;
    private QrCodeService qrCodeService;
    private ModuloRepository moduloRepository;
    private InscricaoCursoMapper mapper;

    InscricaoCursoRepository inscricaoCursoRepository;
    ContaRepository contaRepository;

    public byte[] gerar(Long id) throws NegocioException, ApplicationException {
        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.MSG061));

        if (!inscricaoService.obterCertificadoHabilitado(id)) {
            throw new ApplicationException("Certificado nao pode ser emitido");
        }

        String enderecoValidacao = getEnderecoValidacao();
        String codigoControle = "RORORORORZLFADLLADLDLSLÇ";

        CursoEntity curso = inscricao.getTurma().getCurso();
        List<ModuloEntity> modulos = moduloRepository.buscarModulosPublicados(curso.getId());

        try {
            byte[] qrCodeBytes = qrCodeService.generateQrCode(enderecoValidacao, 150, 150);
        } catch (Exception e) {
            throw new ApplicationException("Falha ao gerar certificado");
        }

        inscricao.setNumeroControle(codigoControle);

        inscricao = inscricaoCursoRepository.save(inscricao);
        
        return null;
    }

    private String getEnderecoValidacao() throws ApplicationException {
        ConfigurableApplicationContext ctx = SpringApplication.run(PortalCapacitacaoApiApplication.class, null);
        Environment env = ctx.getEnvironment();
        String enderecoValidacao;

        try {
            enderecoValidacao = String.format("%s%s%s",
                    env.getProperty("server.web.app-url"),
                    env.getProperty("server.web.app-context"),
                    "/documento/validar");
        } catch (Exception e) {
            throw new ApplicationException("Falha ao gerar certificado");
        }

        return enderecoValidacao;
    }

    public byte[] obter(Long id) throws NegocioException {
        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.MSG061));

        return null;
    }

    public CertificadoValidadoRespDto validar(String controle) {
        String docInvalido = "Documento invalido ou não encontrado";
        CertificadoValidadoRespDto dto = new CertificadoValidadoRespDto();

        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findByNuControle(controle);

        if (inscricao == null) {
            dto.setResult(docInvalido);
            return dto;
        }

        try {
            dto.setCertificado(obter(inscricao.getId()));
        } catch (Exception e) {
            dto.setResult("Falha ao obter certificado");
            return dto;
        }

        dto.setResult("Documento válido");
        return dto;
    }

    public List<InscricaoItemListRespDto> obterMeusCertificados(MeusCertificadosReqDto dto) {
        DynamicParameters parameters = DynamicParameters.get();

        parameters.append("idConta", dto.getIdConta());
        parameters.append("idCurso", dto.getIdCurso());

        List<InscricaoItemListRespDto> itens = mapper.toMapItemList(inscricaoCursoRepository.findNative("meus-certificados", parameters));

        return itens;
    }
}
