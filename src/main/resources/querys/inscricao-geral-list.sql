select
    co.nm_usuario, co.nr_cpf, co.em_usuario, co.ds_cidade, co.cd_pais, co.tp_genero,
    co.dt_nascimento, co.tp_escolaridade, co.tp_vinculo, co.tp_esfera, co.tp_poder,
    co.ds_orgao, co.sg_uf_orgao,
    case
        when co.fl_funcao_comissionada = 'S'
            then 'Sim'
            else 'Não'
                end as fl_funcao_comissionada,
    co.ds_funcao_comissionada,
    c.nm_titulo_curso, tr.nm_trilha,
    to_char(t.dt_inicio_turma, 'dd/MM/yyyy') || case
                                                    when t.dt_fim_turma is null
                                                        then ''
                                                    else  ' a ' || to_char(t.dt_fim_turma, 'dd/MM/yyyy') end as turma,
    ic.st_andamento, ic.dt_inicio, ic.dt_conclusao
from portal_capacitacao.tb_conta co
         inner join portal_capacitacao.tb_inscricao_curso ic on ic.id_conta = co.id_conta
         inner join portal_capacitacao.tb_turma t on t.id_turma = ic.id_turma
         inner join portal_capacitacao.tb_curso c on c.id_curso = t.id_curso
         left outer join (
    select ct.id_curso, listagg(ta.ds_titulo, ', ') within group ( order by ta.ds_titulo) as nm_trilha
    from portal_capacitacao.rl_curso_tipologia ct
             left outer join portal_capacitacao.RL_TRILHA_APRENDIZ_TIPOLOGIA tat on tat.id_tipologia_curso = ct.id_tipologia_curso
             left outer join portal_capacitacao.tb_trilha_aprendizagem ta on ta.id_trilha_aprendizagem = tat.id_trilha_aprendizagem
    group by ct.id_curso
) tr on tr.id_curso = c.id_curso
