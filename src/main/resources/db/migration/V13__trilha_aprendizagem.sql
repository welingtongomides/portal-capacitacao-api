
CREATE TABLE portal_capacitacao.rl_curso_tipologia (
                                                       id_curso_tipologia NUMBER NOT NULL,
                                                       id_tipologia_curso NUMBER NOT NULL,
                                                       id_curso           NUMBER NOT NULL
)
    LOGGING;

ALTER TABLE portal_capacitacao.rl_curso_tipologia ADD CONSTRAINT pk_curso_tipologia PRIMARY KEY ( id_curso_tipologia );

CREATE TABLE portal_capacitacao.rl_trilha_aprendiz_tipologia (
                                                                 id_trilha_aprendiz_tipologia NUMBER NOT NULL,
                                                                 id_trilha_aprendizagem       NUMBER NOT NULL,
                                                                 id_tipologia_curso           NUMBER NOT NULL
)
    LOGGING;

GRANT DELETE, INSERT, SELECT, UPDATE ON portal_capacitacao.rl_trilha_aprendiz_tipologia TO sistema_portal_capacitacao;

ALTER TABLE portal_capacitacao.rl_trilha_aprendiz_tipologia ADD CONSTRAINT pk_trilha_aprendiz_tipologia PRIMARY KEY ( id_trilha_aprendiz_tipologia
    );

CREATE TABLE portal_capacitacao.rl_trilhaaprendizado_arquivo (
                                                                 id_trilhaaprendizado_arquivo NUMBER NOT NULL,
                                                                 id_trilha_aprendizagem       NUMBER,
                                                                 id_arquivo                   NUMBER NOT NULL
)
    LOGGING;

GRANT DELETE, SELECT, UPDATE, INSERT ON portal_capacitacao.rl_trilhaaprendizado_arquivo TO sistema_portal_capacitacao;

ALTER TABLE portal_capacitacao.rl_trilhaaprendizado_arquivo ADD CONSTRAINT pk_trilha_arquivo PRIMARY KEY ( id_trilhaaprendizado_arquivo
    );

CREATE TABLE portal_capacitacao.tb_trilha_aprendizagem (
                                                           id_trilha_aprendizagem NUMBER NOT NULL,
                                                           ds_titulo              VARCHAR2(250) NOT NULL,
                                                           ds_descricao           VARCHAR2(1000) NOT NULL,
                                                           fl_publicado           CHAR(1) DEFAULT 'N' NOT NULL,
                                                           nr_ordenacao           NUMBER NOT NULL,
                                                           dt_criacao             DATE DEFAULT sysdate NOT NULL,
                                                           dt_atualizacao         DATE DEFAULT sysdate NOT NULL,
                                                           id_arquivo             NUMBER NOT NULL
)
    LOGGING;

ALTER TABLE portal_capacitacao.tb_trilha_aprendizagem
    ADD CONSTRAINT ck_tbtrilha_aprendizagem_1 CHECK ( fl_publicado IN ( 'N', 'S' ) );

COMMENT ON COLUMN portal_capacitacao.tb_trilha_aprendizagem.fl_publicado IS
    'Indica se a trilha está publicada (S - Sim, N - Não)';

COMMENT ON COLUMN portal_capacitacao.tb_trilha_aprendizagem.id_arquivo IS
    'Chave para o arquivo de imagem do card.';

CREATE UNIQUE INDEX portal_capacitacao.ix_trilha_aprendizagem_1 ON
    portal_capacitacao.tb_trilha_aprendizagem (
                                               ds_titulo
                                               ASC )
    LOGGING;

GRANT DELETE, INSERT, SELECT, UPDATE ON portal_capacitacao.tb_trilha_aprendizagem TO sistema_portal_capacitacao;

ALTER TABLE portal_capacitacao.tb_trilha_aprendizagem ADD CONSTRAINT pk_tbtrilha_aprendizagem PRIMARY KEY ( id_trilha_aprendizagem );

ALTER TABLE portal_capacitacao.tb_trilha_aprendizagem
    ADD CONSTRAINT fk_arquivo_trilha_aprendizagem FOREIGN KEY ( id_arquivo )
        REFERENCES portal_capacitacao.tb_arquivo ( id_arquivo )
            NOT DEFERRABLE;

ALTER TABLE portal_capacitacao.rl_trilhaaprendizado_arquivo
    ADD CONSTRAINT fk_arquivo_trilhaapren_arquivo FOREIGN KEY ( id_arquivo )
        REFERENCES portal_capacitacao.tb_arquivo ( id_arquivo )
            NOT DEFERRABLE;

ALTER TABLE portal_capacitacao.rl_curso_tipologia
    ADD CONSTRAINT fk_curso_tipologiacurso FOREIGN KEY ( id_curso )
        REFERENCES portal_capacitacao.tb_curso ( id_curso )
            NOT DEFERRABLE;

ALTER TABLE portal_capacitacao.rl_trilha_aprendiz_tipologia
    ADD CONSTRAINT fk_tiplogicurs_trlhaprendtplog FOREIGN KEY ( id_tipologia_curso )
        REFERENCES portal_capacitacao.tb_tipologia_curso ( id_tipologia_curso )
            NOT DEFERRABLE;

ALTER TABLE portal_capacitacao.rl_curso_tipologia
    ADD CONSTRAINT fk_tipologiacurso_cursotipolog FOREIGN KEY ( id_tipologia_curso )
        REFERENCES portal_capacitacao.tb_tipologia_curso ( id_tipologia_curso )
            NOT DEFERRABLE;

ALTER TABLE portal_capacitacao.rl_trilhaaprendizado_arquivo
    ADD CONSTRAINT fk_trilhaaprendi_trilhaarquivo FOREIGN KEY ( id_trilha_aprendizagem )
        REFERENCES portal_capacitacao.tb_trilha_aprendizagem ( id_trilha_aprendizagem )
            NOT DEFERRABLE;

ALTER TABLE portal_capacitacao.rl_trilha_aprendiz_tipologia
    ADD CONSTRAINT fk_trlhaprend_trlhaprentipolog FOREIGN KEY ( id_trilha_aprendizagem )
        REFERENCES portal_capacitacao.tb_trilha_aprendizagem ( id_trilha_aprendizagem )
            NOT DEFERRABLE;
CREATE SEQUENCE portal_capacitacao.sq_curso_tipologia START WITH 1 INCREMENT BY 1 NOCACHE;

GRANT SELECT ON portal_capacitacao.sq_curso_tipologia TO sistema_portal_capacitacao;

CREATE SEQUENCE portal_capacitacao.sq_trilha_aprendiz_tipologia START WITH 1 INCREMENT BY 1 NOCACHE;

GRANT SELECT ON portal_capacitacao.sq_trilha_aprendiz_tipologia TO sistema_portal_capacitacao;

CREATE SEQUENCE portal_capacitacao.sq_trilha_aprendizagem START WITH 1 INCREMENT BY 1 NOCACHE;

GRANT SELECT ON portal_capacitacao.sq_trilha_aprendizagem TO sistema_portal_capacitacao;

CREATE SEQUENCE portal_capacitacao.sq_trilhaaprendizado_arquivo START WITH 1 INCREMENT BY 1 NOCACHE;

GRANT SELECT ON portal_capacitacao.sq_trilhaaprendizado_arquivo TO sistema_portal_capacitacao;
