select c.id_curso, c.NM_TITULO_CURSO
from TB_INSCRICAO_CURSO ic
         inner join tb_turma t on t.ID_TURMA = ic.ID_TURMA
         inner join tb_curso c on c.ID_CURSO = t.ID_CURSO
where 1 = 1
  and ((:status is null or ic.st_inscricao = :status))
  and ((:curso is null or c.id_curso = :curso))
  and ((:conta is null or ic.id_conta = :conta))
order by ic.dt_conclusao desc