select count(*) from (
    select distinct c.id_conta
    from portal_capacitacao.tb_conta c
    where 1 = 1
        and ((:nome is null or c.nm_usuario like :nome))
        and ((:genero is null or c.tp_genero = :genero))
        and ((:orgao is null or c.ds_orgao like :orgao))
        and ((:esfera is null or c.tp_esfera = :esfera))
        and ((:poder is null or c.tp_poder = :poder))
        and ((:genero is null or c.tp_genero = :genero))
        and ((:escolaridade is null or c.tp_escolaridade = :escolaridade))
        and ((:vinculo is null or c.tp_vinculo = :vinculo))
        and ((:comissionado is null or c.fl_funcao_comissionada = :comissionado))
        and ((:funcao is null or c.ds_funcao_comissionada = :funcao))
        and ((:uf is null or c.sg_uf_orgao like :uf))
        and ((:cpf is null or c.nr_cpf = :cpf))
        and ((:email is null or c.em_usuario like :email))
        and ((:cidade is null or c.ds_cidade like :cidade))
        and ((:idade is null or trunc(months_between(sysdate, c.dt_nascimento) / 12) = :idade))
        and c.id_conta in (select id_conta
                       from portal_capacitacao.TB_INSCRICAO_CURSO ic
                                inner join portal_capacitacao.tb_turma t on t.id_turma = ic.ID_TURMA
                                inner join portal_capacitacao.tb_curso c on c.id_curso = t.id_curso
                                left outer join portal_capacitacao.rl_curso_tipologia ct on ct.id_curso = c.id_curso
                                left outer join portal_capacitacao.rl_trilha_aprendiz_tipologia tt
                                                on tt.id_tipologia_curso = ct.id_tipologia_curso
                       where 1 = 1
                         and ((:status is null or ic.st_andamento = :status))
                         and ((:trilha is null or tt.id_trilha_aprendizagem = :trilha))
                         and ((:prazo is null or c.qt_prazo_conclusao = :prazo))
                         and ((:curso is null or c.id_curso = :curso))
                         and ((:data_inicio is null or trunc(t.dt_inicio_turma) >= :data_inicio))
                         and ((:data_fim is null or trunc(t.dt_fim_turma) <= :data_fim))
                         and ((:cargaHoraria is null or c.qt_carga_horaria = :cargaHoraria))
                         and ((:idInstrutor is null or c.id_curso in (select cc.id_curso
                                                                      from portal_capacitacao.rl_curso_conta cc
                                                                      where cc.id_conta = :idInstrutor)
))))

