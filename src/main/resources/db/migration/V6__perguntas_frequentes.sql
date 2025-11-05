CREATE TABLE portal_capacitacao.tb_pergunta_frequente (
    id_pergunta_frequente NUMBER NOT NULL,
    ds_pergunta           VARCHAR2(250) NOT NULL,
    ds_resposta           VARCHAR2(1000) NOT NULL,
    fl_publicado          CHAR(1) DEFAULT 'N' NOT NULL,
    nr_ordenacao          NUMBER NOT NULL,
    dt_criacao            DATE DEFAULT sysdate NOT NULL,
    dt_atualizacao        DATE DEFAULT sysdate NOT NULL
);

ALTER TABLE portal_capacitacao.tb_pergunta_frequente
    ADD CONSTRAINT ck_tbpergunta_frequente_01 CHECK ( fl_publicado IN ( 'N', 'S' ) );

COMMENT ON COLUMN portal_capacitacao.tb_pergunta_frequente.fl_publicado IS
    'Indica se a pergunta está publicada (S - Sim, N - Não)';

ALTER TABLE portal_capacitacao.tb_pergunta_frequente ADD CONSTRAINT pk_tbpergunta_frequente PRIMARY KEY ( id_pergunta_frequente );

CREATE SEQUENCE sq_pergunta_frequente START WITH 1 INCREMENT BY 1 NOCACHE;

GRANT SELECT ON sq_pergunta_frequente TO sistema_portal_capacitacao;
