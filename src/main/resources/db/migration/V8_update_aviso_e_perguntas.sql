alter table portal_capacitacao.tb_aviso add ds_descricao varchar(1000) not null;

CREATE SEQUENCE portal_capacitacao.sq_tipologia_curso START WITH 1 INCREMENT BY 1 NOCACHE;

GRANT SELECT ON portal_capacitacao.sq_tipologia_curso TO sistema_portal_capacitacao;

CREATE UNIQUE INDEX portal_capacitacao.ix_aviso_1 ON portal_capacitacao.tb_aviso (ds_titulo ASC);

CREATE UNIQUE INDEX portal_capacitacao.ix_pergunta_frequente_1 ON portal_capacitacao.tb_pergunta_frequente (                                              ds_pergunta ASC );
