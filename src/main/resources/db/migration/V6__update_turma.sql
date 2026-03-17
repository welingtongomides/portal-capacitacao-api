alter table PORTAL_CAPACITACAO.TB_TURMA add fl_ilimitada CHAR(1) DEFAULT 'N' NOT NULL;

ALTER TABLE portal_capacitacao.tb_turma
    ADD CONSTRAINT ck_turma_fl_ilimitada CHECK ( fl_ilimitada IN ( 'N', 'S' ) );

COMMENT ON COLUMN portal_capacitacao.tb_turma.fl_ilimitada IS
    'Determina se o número de vagas é ilimitado (S-Sim, N-Não)';

