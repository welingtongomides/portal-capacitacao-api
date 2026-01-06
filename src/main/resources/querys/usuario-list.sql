select id_conta, nr_cpf, nm_usuario
from portal_capacitacao.TB_CONTA
where 1 = 1
and ((:cpf is null or trim(nr_cpf) = :cpf))
and ((:nome is null or :nome = '' or nm_usuario like :nome))