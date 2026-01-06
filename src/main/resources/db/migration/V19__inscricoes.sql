CREATE SEQUENCE PORTAL_CAPACITACAO.SQ_INSCRICAO_CURSO START WITH 1 INCREMENT BY 1 NOCACHE;

GRANT SELECT ON PORTAL_CAPACITACAO.SQ_INSCRICAO_CURSO TO sistema_portal_capacitacao;

CREATE TABLE portal_capacitacao.tb_inscricao_curso (
                                                       id_inscricao_curso     NUMBER NOT NULL,
                                                       id_conta               NUMBER(20) NOT NULL,
                                                       id_turma               NUMBER NOT NULL,
                                                       dt_inscricao           DATE DEFAULT sysdate NOT NULL,
                                                       dt_atualizacao         DATE DEFAULT sysdate NOT NULL,
                                                       dt_cancelamento        DATE,
                                                       st_inscricao           NUMBER(1) NOT NULL,
                                                       dt_inicio              DATE,
                                                       dt_ultimo_andamento    DATE DEFAULT sysdate,
                                                       st_andamento           NUMBER(1) NOT NULL,
                                                       st_motivo_cancelamento NUMBER(1),
                                                       nu_inscricao           CHAR(12) NOT NULL
)
    LOGGING;

ALTER TABLE portal_capacitacao.tb_inscricao_curso
    ADD CONSTRAINT ck_inscricao_curso_01 CHECK ( st_inscricao IN ( 0, 1, 2, 3 ) );

ALTER TABLE portal_capacitacao.tb_inscricao_curso
    ADD CONSTRAINT ck_inscricao_curso_02 CHECK ( st_andamento IN ( 0, 1, 2, 3 ) );

ALTER TABLE portal_capacitacao.tb_inscricao_curso
    ADD CONSTRAINT ck_inscricao_curso_03 CHECK ( st_motivo_cancelamento IN ( 1, 2, 3, 4, 5 ) );

COMMENT ON COLUMN portal_capacitacao.tb_inscricao_curso.st_inscricao IS
    'Situação da inscrição:
0. Pendente
1. Aprovada
2. Rejeitada';

COMMENT ON COLUMN portal_capacitacao.tb_inscricao_curso.st_andamento IS
    'Indica o andamento do curso:
0. Não iniciado
1. Iniciado
2. Em andamento
3. Concluído';

COMMENT ON COLUMN portal_capacitacao.tb_inscricao_curso.st_motivo_cancelamento IS
    '1, Me inscrevi por engano
2. Estou sem tempo para concluir as atividades nesse momento
3, Não atendeu minhas expectativas
4, Não trabalho mais na área de gestão de pessoas
5, Outro motivo';

GRANT DELETE, INSERT, SELECT, UPDATE ON portal_capacitacao.tb_inscricao_curso TO sistema_portal_capacitacao;

ALTER TABLE portal_capacitacao.tb_inscricao_curso ADD CONSTRAINT pk_tbinscricao_curso PRIMARY KEY ( id_inscricao_curso );

CREATE TABLE portal_capacitacao.tb_numero_inscricao (
                                                        nu_ano       CHAR(4) NOT NULL,
                                                        nu_inscricao NUMBER NOT NULL
)
    LOGGING;

GRANT DELETE, INSERT, SELECT, UPDATE ON portal_capacitacao.tb_numero_inscricao TO sistema_portal_capacitacao;

ALTER TABLE portal_capacitacao.tb_numero_inscricao ADD CONSTRAINT pk_numero_inscricao PRIMARY KEY ( nu_ano );

ALTER TABLE portal_capacitacao.tb_inscricao_curso
    ADD CONSTRAINT fk_conta_inscricao_curso FOREIGN KEY ( id_conta )
        REFERENCES portal_capacitacao.tb_conta ( id_conta )
        NOT DEFERRABLE;

ALTER TABLE portal_capacitacao.tb_inscricao_curso
    ADD CONSTRAINT fk_turma_inscricao_curso FOREIGN KEY ( id_turma )
        REFERENCES portal_capacitacao.tb_turma ( id_turma )
        NOT DEFERRABLE;
