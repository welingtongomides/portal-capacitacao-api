select *
from (select fc.id_feedback_curso,
             c.nm_usuario,
             c.nr_cpf,
             fc.dt_avaliacao,
             fc.vl_nota,
             fc.ds_avaliacao
      from portal_capacitacao.tb_inscricao_curso ic
               inner join portal_capacitacao.tb_turma t on t.id_turma = ic.id_turma
               inner join portal_capacitacao.tb_curso cur on cur.id_curso = t.id_curso
               inner join portal_capacitacao.tb_conta c on c.id_conta = ic.ID_CONTA
               inner join portal_capacitacao.TB_FEEDBACK_CURSO fc on fc.ID_INSCRICAO_CURSO = ic.ID_INSCRICAO_CURSO
      where 1 = 1
            and ((:idInstrutor is null or t.id_curso in (select cc.id_curso
                                                     from portal_capacitacao.rl_curso_conta cc
                                                     where 1 = 1
                                                       and ((cc.id_conta = :idInstrutor)))
            ))
        and ((:dataInicio is null or trunc(fc.dt_avaliacao) >= trunc(:dataInicio)))
        and ((:dataFim is null or trunc(fc.dt_avaliacao) <= trunc(:dataFim)))
        and ((:idCurso is null or t.id_curso = :idCurso))
        and ((:nota is null or id_feedback_curso in (select fn.id_feedback_curso
                                                     from portal_capacitacao.tb_feedback_nota fn
                                                     where fn.vl_nota = :nota
                                                       and fn.ID_FEEDBACK_CURSO = ID_FEEDBACK_CURSO) ))
      order by fc.dt_avaliacao desc)
where rownum = 1
