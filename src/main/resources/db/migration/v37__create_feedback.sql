alter table portal_capacitacao.TB_TRILHA_APRENDIZAGEM
    drop column ds_titulo_card;

alter table PORTAL_CAPACITACAO.TB_INSCRICAO_CURSO add dt_conclusao date;

CREATE TABLE portal_capacitacao.tb_feedback_curso (
                                                      id_feedback_curso  NUMBER NOT NULL,
                                                      id_inscricao_curso NUMBER NOT NULL,
                                                      dt_avaliacao       DATE NOT NULL,
                                                      ds_avaliacao       VARCHAR2(1000)
)
    LOGGING;

ALTER TABLE portal_capacitacao.tb_feedback_curso ADD CONSTRAINT pk_feedback_curso PRIMARY KEY ( id_feedback_curso );

CREATE TABLE portal_capacitacao.tb_feedback_nota (
                                                     id_feedback_nota  NUMBER NOT NULL,
                                                     nr_tipo           NUMBER(2) NOT NULL,
                                                     vl_nota           NUMBER(2) NOT NULL,
                                                     id_feedback_curso NUMBER NOT NULL
)
    LOGGING;

ALTER TABLE portal_capacitacao.tb_feedback_nota ADD CONSTRAINT pk_feedback_nota PRIMARY KEY ( id_feedback_nota );

ALTER TABLE portal_capacitacao.tb_feedback_nota
    ADD CONSTRAINT FK_FEEDBACKCURSO_FEEDBACKNOTA FOREIGN KEY ( id_feedback_curso )
        REFERENCES portal_capacitacao.tb_feedback_curso ( id_feedback_curso )
            NOT DEFERRABLE;

ALTER TABLE portal_capacitacao.tb_feedback_curso
    ADD CONSTRAINT FK_INSCRICACURSO_FEEDBACKCURSO FOREIGN KEY ( id_inscricao_curso )
        REFERENCES portal_capacitacao.tb_inscricao_curso ( id_inscricao_curso )
            NOT DEFERRABLE;

CREATE SEQUENCE portal_capacitacao.sq_feedback_curso START WITH 1 INCREMENT BY 1 NOCACHE;

GRANT SELECT ON portal_capacitacao.sq_feedback_curso TO portal_capacitacao;

CREATE SEQUENCE portal_capacitacao.sq_feedback_nota START WITH 1 INCREMENT BY 1 NOCACHE;

GRANT SELECT ON portal_capacitacao.sq_feedback_nota TO portal_capacitacao;


