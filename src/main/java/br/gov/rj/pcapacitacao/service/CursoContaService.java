package br.gov.rj.pcapacitacao.service;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.usuario.UsuarioSessaoDto;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoContaEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.repository.ContaRepository;
import br.gov.rj.pcapacitacao.repository.CursoContaRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Data
public class CursoContaService {

    private final CursoContaRepository cursoContaRepository;
    private final ContaRepository contaRepository;
    private final UsuarioSessaoService usuarioSessaoService;

    private static final Logger logger = LoggerFactory.getLogger(CursoContaService.class);

    @Transactional(rollbackFor = Exception.class)
    public void vincularCursoContaLogada(CursoEntity curso) throws ApplicationException {

        UsuarioSessaoDto usuarioSessao = usuarioSessaoService.obterUsuario();

        if(usuarioSessao.getIdConta() == null){
            throw new NegocioException(MessageKeyEnum.MSG061);
        }

        ContaEntity conta = contaRepository.findById(usuarioSessao.getIdConta()).orElseThrow(() -> new NegocioException(MessageKeyEnum.MSG061));

        CursoContaEntity cursoContaEntity = new CursoContaEntity();
        cursoContaEntity.setCurso(curso);
        cursoContaEntity.setConta(conta);

        cursoContaRepository.save(cursoContaEntity);
    }


}
