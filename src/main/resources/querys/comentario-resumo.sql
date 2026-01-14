select
    (select count(*)
     from TB_FEEDBACK_CURSO
     where DS_AVALIACAO is not null
       and trunc(DT_AVALIACAO) >= add_months(sysdate, -3)
    )     as qtd_avaliacoes,
    (select avg(fn.vl_nota) as vl_nota
     from TB_FEEDBACK_NOTA fn
              inner join TB_FEEDBACK_CURSO fc on fc.ID_FEEDBACK_CURSO = fn.ID_FEEDBACK_CURSO
         and trunc(fc.dt_avaliacao) > add_months(sysdate, -3)
    ) as media_avaliacoes
from dual