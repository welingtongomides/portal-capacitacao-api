alter table portal_capacitacao.TB_INSCRICAO_CURSO add ST_CANCELAMENTO_ADM char(1) default 'N' not null;

comment on column portal_capacitacao.TB_INSCRICAO_CURSO.ST_CANCELAMENTO_ADM is 'Cancelamento efetuada pelo administrador';

alter table portal_capacitacao.TB_INSCRICAO_CURSO add id_conta_adm NUMBER(20);

COMMENT ON COLUMN portal_capacitacao.tb_inscricao_curso.id_conta_adm IS
    'ID da conta de administrador que fez a inscrição';

ALTER TABLE portal_capacitacao.tb_inscricao_curso
    ADD CONSTRAINT fk_contaadm_inscricao_curso FOREIGN KEY ( id_conta_adm )
        REFERENCES portal_capacitacao.tb_conta ( id_conta );

ALTER TABLE portal_capacitacao.tb_inscricao_curso
    drop CONSTRAINT ck_inscricao_curso_02;

ALTER TABLE portal_capacitacao.tb_inscricao_curso
    ADD CONSTRAINT ck_inscricao_curso_02 CHECK ( st_andamento IN ( 0, 1, 2, 3, 4, 5 ) );

alter table TB_INSCRICAO_CURSO
    drop column  DT_ULTIMO_ANDAMENTO;
