-------------------- SEQUENCES ------------------------------
CREATE SEQUENCE portal_capacitacao.SQ_TBAVALIACAO START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE SEQUENCE portal_capacitacao.SQ_TBQUESTAO START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE SEQUENCE portal_capacitacao.SQ_TBALTERNATIVA START WITH 1 INCREMENT BY 1 NOCACHE;

GRANT SELECT ON portal_capacitacao.SQ_TBAVALIACAO TO sistema_portal_capacitacao;
GRANT SELECT ON portal_capacitacao.SQ_TBQUESTAO TO sistema_portal_capacitacao;
GRANT SELECT ON portal_capacitacao.SQ_TBALTERNATIVA TO sistema_portal_capacitacao;


-------------------- TB_AVALIACAO ------------------------------
CREATE TABLE portal_capacitacao.TB_AVALIACAO
(
    ID_AVALIACAO           NUMBER                  NOT NULL,
    ID_MODULO              NUMBER                  NOT NULL,
    NM_AVALIACAO           VARCHAR2(250)           NOT NULL,
    QT_TENTATIVAS          NUMBER                  NOT NULL,
    QT_TEMPO_FINALIZAR     NUMBER                  NOT NULL,
    FL_RANDOMIZAR_QUESTOES CHAR(1) DEFAULT 'N'     NOT NULL,
    FL_PUBLICADO           CHAR(1) DEFAULT 'N'     NOT NULL,
    DT_CRIACAO             DATE    DEFAULT sysdate NOT NULL,
    DT_ATUALIZACAO         DATE    DEFAULT sysdate NOT NULL,
    CONSTRAINT PK_TBAVALIACAO PRIMARY KEY (ID_AVALIACAO)
);

ALTER TABLE PORTAL_CAPACITACAO.TB_AVALIACAO
    ADD CONSTRAINT fk_tbmodulo_tbavaliacao FOREIGN KEY (ID_MODULO)
        REFERENCES PORTAL_CAPACITACAO.TB_MODULO (ID_MODULO) ENABLE;

ALTER TABLE portal_capacitacao.TB_AVALIACAO
    ADD CONSTRAINT ck_tbavaliacao_flpublicado CHECK ( FL_PUBLICADO IN ('N', 'S') );

ALTER TABLE portal_capacitacao.TB_AVALIACAO
    ADD CONSTRAINT ck_tbavaliacao_flrandomizarquestoes CHECK ( FL_PUBLICADO IN ('N', 'S') );

-------------------- TB_QUESTAO ------------------------------
CREATE TABLE portal_capacitacao.TB_QUESTAO
(
    ID_QUESTAO     NUMBER               NOT NULL,
    ID_AVALIACAO   NUMBER               NOT NULL,
    DS_QUESTAO     VARCHAR2(4000)       NOT NULL,
    VL_NOTA        NUMBER(4, 2)         NOT NULL,
    DT_CRIACAO     DATE DEFAULT sysdate NOT NULL,
    DT_ATUALIZACAO DATE DEFAULT sysdate NOT NULL,
    CONSTRAINT PK_TBQUESTAO PRIMARY KEY (ID_QUESTAO)
);

ALTER TABLE PORTAL_CAPACITACAO.TB_QUESTAO
    ADD CONSTRAINT fk_tbavaliacao_tbquestao FOREIGN KEY (ID_AVALIACAO)
        REFERENCES PORTAL_CAPACITACAO.TB_AVALIACAO (ID_AVALIACAO) ENABLE;

-------------------- TB_ALTERNATIVA ------------------------------
CREATE TABLE portal_capacitacao.TB_ALTERNATIVA
(
    ID_ALTERNATIVA NUMBER                  NOT NULL,
    ID_QUESTAO     NUMBER                  NOT NULL,
    DS_ALTERNATIVA VARCHAR2(255)           NOT NULL,
    FL_CORRETA     CHAR(1) DEFAULT 'N'     NOT NULL,
    DT_CRIACAO     DATE    DEFAULT sysdate NOT NULL,
    DT_ATUALIZACAO DATE    DEFAULT sysdate NOT NULL,
    CONSTRAINT PK_TBALTERNATIVA PRIMARY KEY (ID_ALTERNATIVA)
);

ALTER TABLE PORTAL_CAPACITACAO.TB_ALTERNATIVA
    ADD CONSTRAINT fk_tbquestao_tbalternativa FOREIGN KEY (ID_QUESTAO)
        REFERENCES PORTAL_CAPACITACAO.TB_QUESTAO (ID_QUESTAO) ENABLE;

ALTER TABLE portal_capacitacao.TB_ALTERNATIVA
    ADD CONSTRAINT ck_tbalternativa_flcorreta CHECK ( FL_CORRETA IN ('N', 'S') );

-------------------- GRANTS ------------------------------
GRANT DELETE, INSERT, SELECT, UPDATE ON portal_capacitacao.TB_AVALIACAO TO sistema_portal_capacitacao;
GRANT DELETE, INSERT, SELECT, UPDATE ON portal_capacitacao.TB_QUESTAO TO sistema_portal_capacitacao;
GRANT DELETE, INSERT, SELECT, UPDATE ON portal_capacitacao.TB_ALTERNATIVA TO sistema_portal_capacitacao;
