
select count(1)
from portal_capacitacao.tb_curso
where 1 = 1
  and ((:titulo is null or :titulo = '' or upper(NM_TITULO_CURSO) like :titulo))
  and ((:status is null or ST_CURSO = :status))
  and ((:modalidade is null or IN_MODALIDADE = :modalidade))
  and ((:publicado is null or FL_PUBLICADO = :publicado))