select *
from (select t.*, rownum rw
      from (
            select id_feedback_curso, null as col1, null as col2, dt_avaliacao, vl_nota, ds_avaliacao
            from (
                select fc.id_feedback_curso,
                         fc.dt_avaliacao,
                         (select avg(fn.vl_nota)
                          from tb_feedback_nota fn
                          where fn.id_feedback_curso = fc.id_feedback_curso) as vl_nota,
                         fc.ds_avaliacao
                  from portal_capacitacao.tb_feedback_curso fc
                           inner join portal_capacitacao.tb_inscricao_curso ic on ic.id_inscricao_curso = fc.id_inscricao_curso
                           inner join portal_capacitacao.tb_turma t on t.id_turma = ic.id_turma
                      and ((t.id_curso in (
                          select cc.id_curso from rl_curso_conta cc where cc.id_conta = :idInstrutor
                      )
                          ))
                  order by fc.dt_avaliacao desc
                )
            where 1 = 1
              and ((:dataInicio is null or trunc(dt_avaliacao) >= trunc(:dataInicio)))
              and ((:dataFim is null or trunc(dt_avaliacao) <= trunc(:dataFim)))
              and ((:nota is null or vl_nota = :nota))
            order by dt_avaliacao desc
            ) t)
where rw >= :rowStart and rw <= :rowEnd