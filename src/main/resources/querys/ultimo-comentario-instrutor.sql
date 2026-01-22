select * from (
    select fc.id_feedback_curso,
                      null                                                as col1,
                      null                                                as col2,
                      fc.dt_avaliacao,
                      (select avg(fn.vl_nota)
                       from tb_feedback_nota fn
                       where fn.id_feedback_curso = fc.id_feedback_curso) as vl_nota,
                      fc.ds_avaliacao
               from portal_capacitacao.tb_inscricao_curso ic
                        inner join portal_capacitacao.tb_turma t on t.id_turma = ic.id_turma
                        inner join portal_capacitacao.tb_curso cur on cur.id_curso = t.id_curso
                   and t.id_curso in (select cc.id_curso
                                      from portal_capacitacao.rl_curso_conta cc
                                      where 1 = 1
                                        and ((cc.id_conta = :idInstrutor)))
                        inner join portal_capacitacao.TB_FEEDBACK_CURSO fc
                                   on fc.ID_INSCRICAO_CURSO = ic.ID_INSCRICAO_CURSO
               order by fc.dt_avaliacao desc
) where rownum = 1