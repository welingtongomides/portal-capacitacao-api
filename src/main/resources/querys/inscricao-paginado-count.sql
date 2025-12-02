select count(1)
from TB_INSCRICAO_CURSO ic
         inner join tb_turma t on t.ID_TURMA = ic.ID_TURMA
         inner join tb_curso c on c.ID_CURSO = t.ID_CURSO
where 1 = 1
  and ((:titulo is null or :titulo = '' or upper(c.NM_TITULO_CURSO) like :titulo))
  and ((:conta is null or ic.id_conta = :conta))
  and (ic.st_inscricao in (0,1))
