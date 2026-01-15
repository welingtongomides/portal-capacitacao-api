select *
from (select t.*, rownum rw
      from (select ic.id_inscricao_curso, cur.nm_titulo_curso, c.nm_usuario, c.nr_cpf, ic.st_motivo_cancelamento, ic.dt_cancelamento
            from TB_INSCRICAO_CURSO ic
                     inner join tb_turma t on t.id_turma = ic.id_turma
                     inner join tb_conta c on c.id_conta = ic.id_conta
                     inner join tb_curso cur on cur.id_curso = t.id_curso
            where 1 = 1
              and ic.dt_cancelamento is not null
              and ((:dtInicio is null or trunc(ic.dt_cancelamento) >= trunc(:dtInicio)))
              and ((:dtFim is null or trunc(ic.dt_cancelamento) <= trunc(:dtFim)))
              and ((:curso is null or t.id_curso = :curso))
              and ((:motivo is null or ic.st_motivo_cancelamento = :motivo))
              and ((:conta is null or ic.id_conta = :conta))
            order by c.nm_usuario) t)
where rw >= :rowStart and rw <= :rowEnd
