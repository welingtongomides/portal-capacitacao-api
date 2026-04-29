select count(*) from (
    select distinct c.id_conta
    from portal_capacitacao.tb_conta c
    where 1 = 1
        and ((:genero is null or c.tp_genero = :genero))
        and ((:orgao is null or c.ds_orgao like :orgao))
        and ((:esfera is null or c.tp_esfera = :esfera))
        and ((:poder is null or c.tp_poder = :poder))
        and ((:escolaridade is null or c.tp_escolaridade = :escolaridade))
        and ((:vinculo is null or c.tp_vinculo = :vinculo))
        and ((:ocupaFuncaoComissionada is null or c.fl_funcao_comissionada = :ocupaFuncaoComissionada))
        and ((:funcaoComissionada is null or c.ds_funcao_comissionada = :funcaoComissionada))
        and ((:uf is null or c.sg_uf_orgao like :uf))
        and ((:codigoPais is null or c.cd_pais like :codigoPais))
        and ((:cidade is null or c.ds_cidade like :cidade))
        and c.id_conta in (
           select id_conta
           from portal_capacitacao.TB_INSCRICAO_CURSO ic
                    inner join portal_capacitacao.tb_turma t on t.id_turma = ic.ID_TURMA
                    inner join portal_capacitacao.tb_curso c on c.id_curso = t.id_curso
                    left outer join portal_capacitacao.rl_curso_tipologia ct on ct.id_curso = c.id_curso
                    left outer join portal_capacitacao.rl_trilha_aprendiz_tipologia tt
                                    on tt.id_tipologia_curso = ct.id_tipologia_curso
           where 1 = 1
             and ((:andamento is null or ic.st_andamento = :andamento))
             and ((:trilha is null or tt.id_trilha_aprendizagem = :trilha))
             and ((:tempoRealizacao is null or c.qt_prazo_conclusao = :tempoRealizacao))
             and ((:curso is null or c.id_curso = :curso))
             and ((:statusTurma is null or t.st_inscricao_turma = :statusTurma))
             and ((:turmaCompleta is null or t.qt_vagas = (
                        select count(*) from PORTAL_CAPACITACAO.TB_INSCRICAO_CURSO where id_turma = t.id_turma
                    )
                 ))
             and ((:anoInscricao is null or extract(year from ic.dt_inscricao) = :anoInscricao))
             and ((:anoCancelamento is null or extract(year from ic.dt_cancelamento) = :anoCancelamento))
             and ((:anoConclusao is null or extract(year from ic.dt_conclusao) = :anoConclusao))
             and ((:anoAbandono is null or (extract(year from ic.dt_inscricao) = :anoAbandono)))
             and ((:cargaHoraria is null or c.qt_carga_horaria <= :cargaHoraria))
             and ((:idInstrutor is null or c.id_curso in (
                    select cc.id_curso
                    from portal_capacitacao.rl_curso_conta cc
                    where cc.id_conta = :idInstrutor
                )
            ))
        )
)

