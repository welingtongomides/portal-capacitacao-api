select * from (
    select t.*, rownum rw
    from (
         select ic.id_inscricao_curso, ic.ID_TURMA, ic.st_andamento, ic.st_inscricao,
                c.id_curso, c.NM_TITULO_CURSO, c.qt_carga_horaria, c.in_tipo_inscricao,
                c.in_modalidade, c.st_curso, c.ds_curso, qt_prazo_conclusao, a.ds_arquivo_blob,
                co.nm_usuario, co.em_usuario, co.nr_cpf, t.dt_inicio_turma, t.dt_fim_turma
         from TB_INSCRICAO_CURSO ic
         inner join tb_turma t on t.ID_TURMA = ic.ID_TURMA
         inner join tb_curso c on c.ID_CURSO = t.ID_CURSO
         inner join tb_conta co on co.id_conta = ic.id_conta
         left outer join tb_arquivo a on a.id_arquivo = c.id_arquivo_imagem_capa
         where 1 = 1
           and ((:nomeCurso is null or :nomeCurso = '' or upper(c.NM_TITULO_CURSO) like :nomeCurso))
           and ((:nomeConta is null or :nomeConta = '' or upper(co.nm_usuario) like :nomeConta))
           and ((:cpf is null or trim(co.nr_cpf) = :cpf))
           and ((:status is null or ic.st_inscricao = :status))
           and ((:conta is null or ic.id_conta = :conta))
         order by co.nm_usuario
    ) t
)
where rw >= :rowStart and rw <= :rowEnd
