select a.ID_ARQUIVO, a.NM_ARQUIVO, a.TP_ARQUIVO, a.DS_ARQUIVO_BLOB
from RL_QUEMSOMOS_BLOCO_ARQUIVO bl
inner join tb_arquivo a on a.ID_ARQUIVO = bl.ID_ARQUIVO
where id_quemsomos_bloco = :bloco