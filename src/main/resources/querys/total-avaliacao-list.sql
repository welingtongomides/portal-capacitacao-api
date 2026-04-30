select extract(month from fc.dt_avaliacao) as nr_mes, avg(fn.vl_nota) as vl_nota
from GESCAP.tb_feedback_curso fc
         inner join gescap.tb_feedback_nota fn on fn.id_feedback_curso = fc.id_feedback_curso
         inner join gescap.tb_inscricao_curso ic on ic.id_inscricao_curso = fc.id_inscricao_curso
         inner join gescap.tb_turma t on t.id_turma = ic.id_turma
where 1 = 1
  and ((extract(year from fc.dt_avaliacao) = :ano))
  and ((:conta is null or ic.id_conta = :conta))
  and ((:curso is null or t.id_curso = :curso))
  and ((:idInstrutor is null or t.id_curso in (
        select cc.id_curso from gescap.rl_curso_conta cc where cc.id_conta = :idInstrutor
      )
    ))
group by extract(month from fc.dt_avaliacao)