select *
from (select t.*, rownum rw
      from (
            select id_feedback_curso, nm_usuario, nr_cpf, dt_avaliacao, vl_nota, ds_avaliacao
            from (
                     select fc.id_feedback_curso,
                            c.nm_usuario,
                            c.nr_cpf,
                            fc.dt_avaliacao,
                            (select avg(fn.vl_nota)
                             from portal_capacitacao.tb_feedback_nota fn
                             where fn.id_feedback_curso = fc.id_feedback_curso) as vl_nota,
                            fc.ds_avaliacao
                     from portal_capacitacao.tb_feedback_curso fc
                              inner join portal_capacitacao.tb_inscricao_curso ic
                                         on ic.id_inscricao_curso = fc.id_inscricao_curso
                              inner join portal_capacitacao.tb_turma t on t.id_turma = ic.id_turma
                              inner join portal_capacitacao.tb_conta c on c.id_conta = ic.id_conta
                     where ((t.id_curso in (select cc.id_curso from portal_capacitacao.rl_curso_conta cc where cc.id_conta = :idInstrutor)
                         ))
                  order by fc.dt_avaliacao desc
                )
            where 1 = 1
              and ((:dataInicio is null or trunc(dt_avaliacao) >= trunc(:dataInicio)))
              and ((:dataFim is null or trunc(dt_avaliacao) <= trunc(:dataFim)))
              and ((
                (:nota is null)
                    or
                id_feedback_curso in (
                    select fn.id_feedback_curso from portal_capacitacao.tb_feedback_nota fn where fn.vl_nota = :nota and fn.ID_FEEDBACK_CURSO = ID_FEEDBACK_CURSO
                )
                ))
            order by dt_avaliacao desc
            ) t)
where rw >= :rowStart and rw <= :rowEnd
