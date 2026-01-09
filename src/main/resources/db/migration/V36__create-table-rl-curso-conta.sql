CREATE SEQUENCE portal_capacitacao.sq_curso_conta START WITH 1 INCREMENT BY 1 NOCACHE;

CREATE TABLE portal_capacitacao.rl_curso_conta
(
    ID_CURSO_CONTA NUMBER NOT NULL,
    ID_CONTA       NUMBER NOT NULL,
    ID_CURSO       NUMBER NOT NULL,
    DT_CADASTRO    DATE   NOT NULL
);

ALTER TABLE portal_capacitacao.rl_curso_conta
    ADD CONSTRAINT pk_curso_conta PRIMARY KEY (ID_CURSO_CONTA);

ALTER TABLE portal_capacitacao.rl_curso_conta
    ADD CONSTRAINT fk_tbconta_rl_curso_conta FOREIGN KEY (ID_CONTA)
        REFERENCES portal_capacitacao.tb_conta (ID_CONTA)
        NOT DEFERRABLE;

ALTER TABLE portal_capacitacao.rl_curso_conta
    ADD CONSTRAINT fk_tbcurso_rl_curso_conta FOREIGN KEY (ID_CURSO)
        REFERENCES portal_capacitacao.tb_curso (ID_CURSO)
        NOT DEFERRABLE;

GRANT DELETE, INSERT, SELECT, UPDATE ON portal_capacitacao.rl_curso_conta TO sistema_portal_capacitacao;
GRANT SELECT ON portal_capacitacao.sq_curso_conta TO sistema_portal_capacitacao;



