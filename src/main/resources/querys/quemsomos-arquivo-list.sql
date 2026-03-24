select a.ID_ARQUIVO, a.NM_ARQUIVO, a.TP_ARQUIVO
from portal_capacitacao.RL_QUEMSOMOS_BLOCO_ARQUIVO bl
inner join portal_capacitacao.tb_arquivo a on a.ID_ARQUIVO = bl.ID_ARQUIVO
where bl.id_quemsomos_bloco = :bloco