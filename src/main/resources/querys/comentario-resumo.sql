select
    (
        select count(*)
        from tb_feedback_curso fc
                 inner join tb_inscricao_curso ic on ic.id_inscricao_curso = fc.id_inscricao_curso
                 inner join tb_turma t on t.id_turma = ic.id_turma
                 inner join tb_curso c on c.id_curso = t.id_curso
                 inner join rl_curso_conta cc on cc.id_curso = t.id_curso
        where 1 = 1
          and ((:idInstrutor is null and cc.id_conta = :idInstrutor))
          and trunc(fc.DT_AVALIACAO) >= trunc(add_months(sysdate, -3))
    )     as qtd_avaliacoes,
    (
        select avg(vl_nota) from (
                                     select fc.VL_NOTA
                                     from tb_feedback_curso fc
                                              inner join tb_inscricao_curso ic on ic.id_inscricao_curso = fc.id_inscricao_curso
                                              inner join tb_turma t on t.id_turma = ic.id_turma
                                              inner join tb_curso c on c.id_curso = t.id_curso
                                              inner join rl_curso_conta cc on cc.id_curso = t.id_curso
                                     where 1 = 1
                                       and ((:idInstrutor is null and cc.id_conta = :idInstrutor))
                                       and trunc(fc.DT_AVALIACAO) >= trunc(add_months(sysdate, -3)))
    ) as media_avaliacoes
from dual
