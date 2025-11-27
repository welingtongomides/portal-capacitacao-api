package br.gov.rj.pcapacitacao.service;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoCursoRespDto;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.TurmaEntity;
import br.gov.rj.pcapacitacao.model.enums.StatusInscricaoCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoInscricaoCursoEnum;
import br.gov.rj.pcapacitacao.model.mapper.InscricaoCursoMapper;
import br.gov.rj.pcapacitacao.repository.ContaRepository;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.TurmaRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Data
public class InscricaoService {
    private MailService mailService;
    private InscricaoCursoRepository inscricaoCursoRepository;
    private ContaRepository contaRepository;
    private TurmaRepository turmaRepository;
    private InscricaoCursoMapper mapper;

    private String obterTextoConfirmacaoInscricao(String curso, String link) {
        StringBuilder sb = new StringBuilder();

        sb.append("Prezado(a) aluno(a),\n\n");
        sb.append("Sua inscrição no curso %s(nome do curso) da EGesperj foi concluída com sucesso. \n\n");
        sb.append("Acesse o conteúdo através do link %s e fique atento ao prazo para conclusão das atividades.\n\n");
        sb.append("Bons estudos!\n\n");
        sb.append("Atenciosamente,\n\n");
        sb.append("Escola de Gestão de Pessoas do Estado do Rio de Janeiro");
        String result = String.format(sb.toString(), curso, link);

        return result;
    }

    public InscricaoCursoRespDto incluir2(Long idConta, Long idTurma) throws ApplicationException, NegocioException {
        mailService.enviarEmail("fenix@tarea.local",
                "jaime.oliveira@tarea.com.br",
                "Confirmação de Inscrição",
                obterTextoConfirmacaoInscricao("turma.getCurso().getTituloCurso()", "link")
        );
        return null;
    }

    public InscricaoCursoRespDto incluir(Long idConta, Long idTurma) throws ApplicationException, NegocioException {
        InscricaoCursoEntity inscricao = new InscricaoCursoEntity();
        ContaEntity conta = contaRepository.findById(idConta).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
        TurmaEntity turma = turmaRepository.findById(idTurma).orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));

        // não permite inscrição se já está inscrito no curso
        List<InscricaoCursoEntity> lista = inscricaoCursoRepository.obterInscricoesByContaCurso(idConta, turma.getCurso().getId());

        if (lista != null && !lista.isEmpty()) {
            throw new NegocioException(MessageKeyEnum.MSG205);
        }

        inscricao.setConta(conta);
        inscricao.setTurma(turma);

        if (turma.getCurso().getTipoInscricao().equals(TipoInscricaoCursoEnum.APROVACAO_INDIVIDUAL)) {
            inscricao.setStatusInscricao(StatusInscricaoCursoEnum.PENDENTE);
        } else {
            inscricao.setStatusInscricao(StatusInscricaoCursoEnum.APROVADA);
        }

        inscricao = inscricaoCursoRepository.save(inscricao);

        String link = "link de acesso";


        return mapper.toDto(inscricao);
    }

}
