select count(1)
from gescap.TB_INSCRICAO_CURSO ic
         inner join gescap.tb_turma t on t.ID_TURMA = ic.ID_TURMA
         inner join gescap.tb_curso c on c.ID_CURSO = t.ID_CURSO
         inner join gescap.tb_conta co on co.id_conta = ic.id_conta
         left outer join GESCAP.TB_FEEDBACK_CURSO fc on fc.ID_INSCRICAO_CURSO = ic.ID_INSCRICAO_CURSO
where 1 = 1
  and ((:nomeCurso is null or :nomeCurso = '' or upper(c.NM_TITULO_CURSO) like :nomeCurso))
  and ((:nomeConta is null or :nomeConta = '' or upper(co.nm_usuario) like :nomeConta))
  and ((:cpf is null or trim(co.nr_cpf) = :cpf))
  and ((:status is null or ic.st_inscricao = :status))
  and ((:andamento is null or ic.st_andamento = :andamento))
  and ((:numandamento = 4 and      ( ic.ST_ANDAMENTO = 4 or ic.ST_INSCRICAO = 3)))
  and ((:percentual is null or cast(gescap.get_progresso(ic.id_inscricao_curso, c.id_curso) as integer) = :percentual))
  and ((:conta is null or ic.id_conta = :conta))
  and ((:idInstrutor is null or c.id_curso in (
        select cc.id_curso from gescap.rl_curso_conta cc where cc.id_conta = :idInstrutor))
      )
