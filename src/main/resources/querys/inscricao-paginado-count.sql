select count(1)
from TB_INSCRICAO_CURSO ic
         inner join tb_turma t on t.ID_TURMA = ic.ID_TURMA
         inner join tb_curso c on c.ID_CURSO = t.ID_CURSO
         inner join tb_conta co on co.id_conta = ic.id_conta
         left outer join tb_arquivo a on a.id_arquivo = c.id_arquivo_imagem_capa
where 1 = 1
  and ((:titulo is null or :titulo = '' or upper(c.NM_TITULO_CURSO) like :titulo))
  and ((:conta is null or ic.id_conta = :conta))
  and (ic.st_inscricao in (0,1))
