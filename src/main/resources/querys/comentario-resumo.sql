select
    (
        select count(*)
        from gescap.tb_feedback_curso fc
                 inner join gescap.tb_inscricao_curso ic on ic.id_inscricao_curso = fc.id_inscricao_curso
                 inner join gescap.tb_turma t on t.id_turma = ic.id_turma
                 inner join gescap.tb_curso c on c.id_curso = t.id_curso
        where 1 = 1
          and ((:idInstrutor is null or c.id_curso in (select id_curso from gescap.rl_curso_conta where id_conta = :idInstrutor)))
          and ((:idCurso is null or c.id_curso = :idCurso))
          and ((:ano is null or extract(year from fc.dt_avaliacao) = :ano))
    )     as qtd_avaliacoes,
    (
        select avg(vl_nota) from (
             select fc.VL_NOTA
             from gescap.tb_feedback_curso fc
                      inner join gescap.tb_inscricao_curso ic on ic.id_inscricao_curso = fc.id_inscricao_curso
                      inner join gescap.tb_turma t on t.id_turma = ic.id_turma
                      inner join gescap.tb_curso c on c.id_curso = t.id_curso
                      inner join gescap.rl_curso_conta cc on cc.id_curso = t.id_curso
             where 1 = 1
               and ((:idInstrutor is null or c.id_curso in (select id_curso from gescap.rl_curso_conta where id_conta = :idInstrutor)))
               and ((:idCurso is null or c.id_curso = :idCurso))
               and ((:ano is null or extract(year from fc.dt_avaliacao) = :ano))
        )
    ) as media_avaliacoes
from dual
