package br.gov.rj.pcapacitacao.service;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.aviso.AvisoItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloRespDto;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloLinksEntity;
import br.gov.rj.pcapacitacao.model.mapper.ModuloLinksMapper;
import br.gov.rj.pcapacitacao.model.mapper.ModuloMapper;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.ModuloLinksRepository;
import br.gov.rj.pcapacitacao.repository.ModuloRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Data
public class ModuloService {

    private ModuloRepository repository;
    private CursoRepository cursoRepository;
    private ModuloMapper mapper;
    private ModuloLinksMapper moduloLinksMapper;
    private ModuloLinksRepository moduloLinksRepository;

    @Transactional(rollbackFor = Exception.class)
    public ModuloRespDto incluir(@Valid ModuloReqDto request) throws ApplicationException {
        CursoEntity cursoEntity = cursoRepository.findById(request.getIdCurso())
                .orElseThrow(RecursoNaoEncontradoException::new);

        ModuloEntity modulo = mapper.toEntity(request);
        modulo.setCurso(cursoEntity);

        List<ModuloLinksEntity> links = request.getLinks().stream()
                .map(linkDto -> {
                    ModuloLinksEntity link = moduloLinksMapper.toEntity(linkDto);
                    link.setModulo(modulo); // Associa
                    return link;
                })
                .collect(Collectors.toList());
        modulo.setLinks(links);

        ModuloEntity saved = repository.save(modulo);
        return mapper.toDto(saved);
    }

    @Transactional(rollbackFor = Exception.class)
    public ModuloRespDto alterar(Long id, @Valid ModuloReqDto request) throws ApplicationException {

        if (request.getId() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        if (!id.equals(request.getId())) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        ModuloEntity entity = repository.findById(request.getId())
                .orElseThrow(RecursoNaoEncontradoException::new);

        mapper.updateEntityFromDto(entity, request);

        entity.getLinks().clear();

        if (request.getLinks() != null) {
            List<ModuloLinksEntity> novosLinks = request.getLinks().stream()
                    .map(linkDto -> {
                        ModuloLinksEntity link = moduloLinksMapper.toEntity(linkDto);
                        link.setModulo(entity); // 🔥 ESSENCIAL
                        return link;
                    })
                    .collect(Collectors.toList());

            entity.getLinks().addAll(novosLinks);
        }

        ModuloEntity response = repository.save(entity);
        return mapper.toDto(response);
    }

    public ModuloRespDto obter(Long id) throws RecursoNaoEncontradoException {
        ModuloEntity entity = repository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        return mapper.toDto(entity);
    }

    public void deletar(Long id) throws RecursoNaoEncontradoException {
        ModuloEntity entity = repository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        repository.delete(entity);
    }

    public PageableRespDto<ModuloRespDto> obterModulosCursos(Long idCurso, Integer pageNumber, Integer pageSize) throws RecursoNaoEncontradoException {
        cursoRepository.findById(idCurso).orElseThrow(RecursoNaoEncontradoException::new);
        Page<ModuloEntity> modulos = repository.findAllByCursoId(idCurso, PageRequest.of(pageNumber, pageSize));
        List<ModuloRespDto> moduloResp = mapper.toDto(modulos.getContent());

        PageableRespDto<ModuloRespDto> response = PaginacaoUtils.toPageMap(DynamicParameters.get(), moduloResp.size(),
                pageNumber, pageSize);

        response.setContent(moduloResp);

        return response;
    }
}
