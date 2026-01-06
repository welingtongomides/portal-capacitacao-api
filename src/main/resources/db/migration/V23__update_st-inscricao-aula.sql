alter table TB_TURMA
    modify ST_INSCRICAO_TURMA default 0;

COMMENT ON COLUMN portal_capacitacao.tb_turma.st_inscricao_turma IS
    'Situação da turma: 0. em breve. 1. aberto, 2. encerrado';

ALTER TABLE portal_capacitacao.tb_turma
    ADD CONSTRAINT ck_turma_1 CHECK ( st_inscricao_turma IN ( 0, 1, 2 ) );