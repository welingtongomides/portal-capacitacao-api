alter table tb_inscricao_curso add nr_controle varchar2(32);
alter table RL_AVALIACAO_CURSO rename column FL_APROVADO to FL_CONCLUIDO;
ALTER TABLE TB_INSCRICAO_CURSO ADD VL_NOTA_FINAL NUMBER(5,2);

create or replace function get_progresso(p_inscricao number, p_curso number) return number as
    v_aval_realizado number;
    v_aula_realizado number;
    v_aval_previsto number;
    v_aula_previsto number;
    v_total_realizado number;
    v_total_previsto number;

begin
    select count(*) into v_aval_previsto
    from PORTAL_CAPACITACAO.TB_MODULO m
             inner join portal_capacitacao.TB_AVALIACAO a on a.ID_MODULO = m.ID_MODULO
    where 1 = 1
      AND ((m.ID_CURSO = p_curso))
      and m.FL_PUBLICADO = 'S' and a.FL_PUBLICADO = 'S';

    select count(*) into v_aula_previsto
    from portal_capacitacao.TB_MODULO m
             inner join portal_capacitacao.TB_AULA a on a.ID_MODULO = m.ID_MODULO
    where 1 = 1
      AND ((m.ID_CURSO = p_curso))
      and m.FL_PUBLICADO = 'S' and a.FL_PUBLICADO = 'S';

    select count(*) into v_aval_realizado
    from portal_capacitacao.TB_INSCRICAO_CURSO ic
             inner join portal_capacitacao.rl_AVALIACAO_curso a on a.id_inscricao_curso = ic.id_inscricao_curso
    where ic.id_inscricao_curso = p_inscricao;

    select count(*) into v_aula_realizado
    from portal_capacitacao.TB_INSCRICAO_CURSO ic
             inner join portal_capacitacao.rl_Andamento_curso a on a.id_inscricao_curso = ic.id_inscricao_curso
    where ic.id_inscricao_curso = p_inscricao;

    v_total_realizado := v_aval_realizado + v_aula_realizado;
    v_total_previsto := v_aval_previsto + v_aula_previsto;

    if (v_total_previsto = 0) then
        return 0;
    end if;

    return v_total_realizado * 100 / v_total_previsto;
end;
/
