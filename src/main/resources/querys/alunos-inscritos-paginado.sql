select *
from (select t.*, rownum rw
      from (select distinct ic.id_inscricao_curso, cur.nm_titulo_curso, c.nm_usuario,
                            c.nr_cpf, ic.dt_inscricao, ic.st_andamento,
                            cast(portal_capacitacao.get_progresso(ic.id_inscricao_curso, cur.id_curso) as integer)
            from portal_capacitacao.TB_INSCRICAO_CURSO ic
                     inner join portal_capacitacao.tb_turma t on t.id_turma = ic.id_turma
                     inner join portal_capacitacao.tb_curso cr on cr.id_curso = t.id_curso
                     inner join portal_capacitacao.tb_conta c on c.id_conta = ic.id_conta
                     inner join portal_capacitacao.tb_curso cur on cur.id_curso = t.id_curso
                     left outer join portal_capacitacao.rl_curso_tipologia ct on ct.id_curso = t.id_curso
                     left outer join portal_capacitacao.rl_trilha_aprendiz_tipologia tt on tt.id_tipologia_curso = ct.id_tipologia_curso
            where 1 = 1
              and ((:curso is null or t.id_curso = :curso))
              and ((:motivo is null or ic.st_motivo_cancelamento = :motivo))
              and ((:conta is null or ic.id_conta = :conta))
              and ((:genero is null or c.tp_genero = :genero))
              and ((:orgao is null or c.ds_orgao like :orgao))
              and ((:esfera is null or c.tp_esfera = :esfera))
              and ((:poder is null or c.tp_poder = :poder))
              and ((:genero is null or c.tp_genero = :genero))
              and ((:escolaridade is null or c.tp_escolaridade = :escolaridade))
              and ((:vinculo is null or c.tp_vinculo = :vinculo))
              and ((:ocupaFuncaoComissionada is null or c.fl_funcao_comissionada = :ocupaFuncaoComissionada))
              and ((:funcaoComissionada is null or c.ds_funcao_comissionada = :funcaoComissionada))
              and ((:uf is null or c.sg_uf_orgao like :uf))
              and ((:cidade is null or c.ds_cidade like :cidade))
              and ((:idInstrutor is null or :idInstrutor in (select cc.id_conta from portal_capacitacao.rl_curso_conta cc where cc.id_curso = cur.id_curso)))
              and ((:andamento is null or ic.st_andamento = :andamento))
              and ((:trilha is null or tt.id_trilha_aprendizagem = :trilha))
              and ((:tempoRealizacao is null or cr.qt_prazo_conclusao = :tempoRealizacao))
              and ((:curso is null or t.id_curso = :curso))
              and ((:anoInscricao is null or extract(year from ic.dt_inscricao) = :anoInscricao))
              and ((:cargaHoraria is null or cr.qt_carga_horaria <= :cargaHoraria))
              and ((:statusTurma is null or t.st_inscricao_turma = :statusTurma))
              and ((:turmaCompleta is null or t.qt_vagas = (
                        select count(*) from PORTAL_CAPACITACAO.TB_INSCRICAO_CURSO where id_turma = t.id_turma
                    )
                ))
            order by c.nm_usuario, ic.dt_inscricao) t
      )
where rw >= :rowStart and rw <= :rowEnd
