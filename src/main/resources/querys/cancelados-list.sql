select ic.id_inscricao_curso, cur.nm_titulo_curso, c.nm_usuario, c.nr_cpf, ic.st_motivo_cancelamento, ic.dt_cancelamento
from TB_INSCRICAO_CURSO ic
         inner join tb_turma t on t.id_turma = ic.id_turma
         inner join tb_conta c on c.id_conta = ic.id_conta
         inner join tb_curso cur on cur.id_curso = t.id_curso
where ic.dt_cancelamento is not null
order by c.nm_usuario