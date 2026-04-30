select fc.id_feedback_curso, c.nm_usuario, c.nr_cpf, fc.dt_avaliacao,
       (select avg(fn.vl_nota) from gescap.tb_feedback_nota fn where fn.id_feedback_curso = fc.id_feedback_curso) as vl_nota,
       fc.ds_avaliacao
from gescap.tb_feedback_curso fc
         inner join gescap.tb_inscricao_curso ic on ic.id_inscricao_curso = fc.id_inscricao_curso
         inner join gescap.tb_conta c on c.id_conta = ic.id_conta
where fc.dt_avaliacao = (
    select max(dt_avaliacao)
    from gescap.tb_feedback_curso
    where ds_avaliacao is not null
    )
