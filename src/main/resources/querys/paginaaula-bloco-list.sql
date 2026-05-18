select id_pagina_aula_bloco, nm_titulo, ds_descricao, tp_tipo_conteudo, fl_exibir_na_pagina
from gescap.tb_pagina_aula_bloco
where 1 = 1
   and fl_publicado = 'S'
   and ((id_pagina_aula = :paginaAula))
order by nr_ordenacao
