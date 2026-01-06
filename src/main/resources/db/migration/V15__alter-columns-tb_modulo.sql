ALTER TABLE portal_capacitacao.tb_modulo DROP COLUMN DS_MODULO;
ALTER TABLE portal_capacitacao.tb_modulo DROP COLUMN DS_OUTRAS_INFORMACOES;

ALTER TABLE portal_capacitacao.tb_modulo ADD DS_MODULO CLOB;
ALTER TABLE portal_capacitacao.tb_modulo ADD DS_OUTRAS_INFORMACOES CLOB;