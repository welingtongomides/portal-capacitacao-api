alter table PORTAL_CAPACITACAO.TB_TURMA add fl_ilimitada CHAR(1) DEFAULT 'N' NOT NULL;

ALTER TABLE portal_capacitacao.tb_turma
    ADD CONSTRAINT ck_turma_fl_ilimitada CHECK ( fl_ilimitada IN ( 'N', 'S' ) );

COMMENT ON COLUMN portal_capacitacao.tb_turma.fl_ilimitada IS
    'Determina se o número de vagas é ilimitado (S-Sim, N-Não)';

alter table PORTAL_CAPACITACAO.TB_TURMA_AUD add fl_ilimitada CHAR(1) DEFAULT 'N' NOT NULL;
COMMENT ON COLUMN portal_capacitacao.tb_turma_aud.fl_ilimitada IS
    'Determina se o número de vagas é ilimitado (S-Sim, N-Não)';

ALTER TABLE portal_capacitacao.tb_turma_aud
    ADD CONSTRAINT ck_turmaaud_fl_ilimitada CHECK ( fl_ilimitada IN ( 'N', 'S' ) )
