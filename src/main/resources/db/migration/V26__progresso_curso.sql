ALTER TABLE portal_capacitacao.tb_modulo
    ADD CONSTRAINT fk_curso_modulo FOREIGN KEY ( id_curso )
        REFERENCES portal_capacitacao.tb_curso ( id_curso );

CREATE INDEX portal_capacitacao.ix_aula_conteudo_1 ON
    portal_capacitacao.tb_aula_conteudo (id_aula);


CREATE INDEX portal_capacitacao.ix_aula_1 ON
    portal_capacitacao.tb_aula (id_modulo);

CREATE INDEX portal_capacitacao.ix_modulo_1 ON
    portal_capacitacao.tb_modulo (id_curso);


CREATE INDEX portal_capacitacao.ix_modulo_conteudo_1 ON
    portal_capacitacao.tb_modulo_conteudo (id_modulo);

CREATE INDEX portal_capacitacao.ix_modulo_links_mtrl_apoio_1 ON
    portal_capacitacao.tb_modulo_links_mtrl_apoio (id_modulo);

CREATE INDEX portal_capacitacao.ix_modulo_links_conteudo_1 ON
    portal_capacitacao.tb_modulo_links_conteudo (id_modulo);

ALTER TABLE portal_capacitacao.tb_inscricao_curso add id_ultimo_andamento number;



CREATE TABLE portal_capacitacao.rl_andamento_curso (
                                                       id_andamento_curso NUMBER NOT NULL,
                                                       id_inscricao_curso NUMBER NOT NULL,
                                                       dt_andamento       DATE NOT NULL,
                                                       id_aula            NUMBER(38) NOT NULL
)
    LOGGING;

GRANT DELETE, INSERT, SELECT, UPDATE ON portal_capacitacao.rl_andamento_curso TO sistema_portal_capacitacao;

ALTER TABLE portal_capacitacao.rl_andamento_curso ADD CONSTRAINT pk_andamento_curso PRIMARY KEY ( id_andamento_curso );

CREATE TABLE portal_capacitacao.rl_avaliacao_curso (
                                                       id_avaliacao_curso NUMBER NOT NULL,
                                                       id_avaliacao       NUMBER NOT NULL,
                                                       id_inscricao_curso NUMBER NOT NULL,
                                                       dt_avaliacao       DATE NOT NULL,
                                                       vl_nota            NUMBER(4, 2)
)
    LOGGING;

ALTER TABLE portal_capacitacao.rl_avaliacao_curso ADD CONSTRAINT pk_avaliacao_curso PRIMARY KEY ( id_avaliacao_curso );

CREATE TABLE portal_capacitacao.rl_avaliacao_questao (
                                                         id_avaliacao_questao NUMBER NOT NULL,
                                                         id_avaliacao_curso   NUMBER NOT NULL,
                                                         id_questao           NUMBER NOT NULL,
                                                         vl_nota              NUMBER(4, 2) NOT NULL
)
    LOGGING;

ALTER TABLE portal_capacitacao.rl_avaliacao_questao ADD CONSTRAINT pk_avaliacao_questao PRIMARY KEY ( id_avaliacao_questao );

ALTER TABLE portal_capacitacao.rl_andamento_curso
    ADD CONSTRAINT fk_aula_andamento_curso FOREIGN KEY ( id_aula )
        REFERENCES portal_capacitacao.tb_aula ( id_aula )
            NOT DEFERRABLE;

ALTER TABLE portal_capacitacao.rl_avaliacao_questao
    ADD CONSTRAINT fk_avalia_curso_avalia_questao FOREIGN KEY ( id_avaliacao_curso )
        REFERENCES portal_capacitacao.rl_avaliacao_curso ( id_avaliacao_curso )
            NOT DEFERRABLE;

ALTER TABLE portal_capacitacao.rl_avaliacao_curso
    ADD CONSTRAINT fk_avaliacao_avaliacao_curso FOREIGN KEY ( id_avaliacao )
        REFERENCES portal_capacitacao.tb_avaliacao ( id_avaliacao )
            NOT DEFERRABLE;

ALTER TABLE portal_capacitacao.rl_avaliacao_curso
    ADD CONSTRAINT fk_inscricaocurs_avaliacaocurs FOREIGN KEY ( id_inscricao_curso )
        REFERENCES portal_capacitacao.tb_inscricao_curso ( id_inscricao_curso )
            NOT DEFERRABLE;

ALTER TABLE portal_capacitacao.rl_andamento_curso
    ADD CONSTRAINT fk_inscriccurso_andamentocurso FOREIGN KEY ( id_inscricao_curso )
        REFERENCES portal_capacitacao.tb_inscricao_curso ( id_inscricao_curso )
            NOT DEFERRABLE;

ALTER TABLE portal_capacitacao.rl_avaliacao_questao
    ADD CONSTRAINT fk_questao_avaliacao_questao FOREIGN KEY ( id_questao )
        REFERENCES portal_capacitacao.tb_questao ( id_questao )
            NOT DEFERRABLE;

CREATE SEQUENCE portal_capacitacao.sq_andamento_curso START WITH 1 INCREMENT BY 1 NOCACHE;

GRANT SELECT ON portal_capacitacao.sq_andamento_curso TO sistema_portal_capacitacao;

CREATE SEQUENCE portal_capacitacao.sq_avaliacao_curso START WITH 1 INCREMENT BY 1 NOCACHE;

GRANT SELECT ON portal_capacitacao.sq_avaliacao_curso TO sistema_portal_capacitacao;

CREATE SEQUENCE portal_capacitacao.sq_avaliacao_questao START WITH 1 INCREMENT BY 1 NOCACHE;

GRANT SELECT ON portal_capacitacao.sq_avaliacao_questao TO sistema_portal_capacitacao;

ALTER TABLE portal_capacitacao.tb_inscricao_curso
    ADD CONSTRAINT fk_andamentocurs_inscricaocurs FOREIGN KEY ( id_ultimo_andamento )
        REFERENCES portal_capacitacao.rl_andamento_curso ( id_andamento_curso );

