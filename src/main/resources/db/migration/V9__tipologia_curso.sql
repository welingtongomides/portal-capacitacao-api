CREATE TABLE portal_capacitacao.tb_tipologia_curso (
    id_tipologia_curso NUMBER NOT NULL,
    ds_titulo          VARCHAR2(250) NOT NULL,
    ds_descricao       VARCHAR2(1000) NOT NULL,
    fl_publicado       CHAR(1) DEFAULT 'N' NOT NULL,
    nr_ordenacao       NUMBER NOT NULL,
    dt_criacao         DATE DEFAULT sysdate NOT NULL,
    dt_atualizacao     DATE DEFAULT sysdate NOT NULL
);

ALTER TABLE portal_capacitacao.tb_tipologia_curso
    ADD CONSTRAINT ck_tbtipologia_curso_01 CHECK ( fl_publicado IN ( 'N', 'S' ) );

COMMENT ON COLUMN portal_capacitacao.tb_tipologia_curso.fl_publicado IS
    'Indica se a pergunta está publicada (S - Sim, N - Não)';

CREATE UNIQUE INDEX portal_capacitacao.ix_tipologia_curso_1 ON portal_capacitacao.tb_tipologia_curso (ds_titulo ASC );

GRANT DELETE, INSERT, SELECT, UPDATE ON portal_capacitacao.tb_tipologia_curso TO sistema_portal_capacitacao;

ALTER TABLE portal_capacitacao.tb_tipologia_curso ADD CONSTRAINT pk_tbtipologia_curso PRIMARY KEY ( id_tipologia_curso );

CREATE SEQUENCE portal_capacitacao.sq_tipologia_curso START WITH 1 INCREMENT BY 1 NOCACHE;

GRANT SELECT ON portal_capacitacao.sq_tipologia_curso TO sistema_portal_capacitacao;
