select * from (
    select t.*, rownum rw
    from (
         select ic.id_inscricao_curso, ic.ID_TURMA, ic.st_andamento, ic.st_inscricao,
                c.id_curso, c.NM_TITULO_CURSO, c.qt_carga_horaria
         from TB_INSCRICAO_CURSO ic
                  inner join tb_turma t on t.ID_TURMA = ic.ID_TURMA
                  inner join tb_curso c on c.ID_CURSO = t.ID_CURSO
         where 1 = 1
           and ((:nomeCurso is null or :nomeCurso = '' or upper(c.NM_TITULO_CURSO) like :nomeCurso))
           and ((:categoria is null or ic.st_andamento = :categoria))
    ) t
)
where rw >= :rowStart and rw <= :rowEnd
