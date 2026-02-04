COMMENT ON TABLE RL_ANDAMENTO_CURSO IS 'Tabela responsável por armazenar os andamentos do curso.'
;

COMMENT ON COLUMN RL_ANDAMENTO_CURSO.ID_ANDAMENTO_CURSO IS 'Chave primária da tabela  TB_ANDAMENTO_CURSO' 
;

COMMENT ON COLUMN RL_ANDAMENTO_CURSO.ID_INSCRICAO_CURSO IS 'Chave primária da tabela  TB_INSCRICAO_CURSO' 
;

COMMENT ON COLUMN RL_ANDAMENTO_CURSO.DT_ANDAMENTO IS 'Data do andamento do curso' 
;

COMMENT ON COLUMN RL_ANDAMENTO_CURSO.ID_AULA IS 'Chave primária da tabela  TB_AULA' 
;

COMMENT ON TABLE RL_AVALIACAO_CURSO IS 'Tabela responsável por armazenar  as notas de avaliação (provas) realizadas pelo usuário no andamento do curso'
;

COMMENT ON COLUMN RL_AVALIACAO_CURSO.ID_AVALIACAO_CURSO IS 'Chave primária da tabela  TB_AVALIACAO_CURSO' 
;

COMMENT ON COLUMN RL_AVALIACAO_CURSO.ID_AVALIACAO IS 'Chave primária da tabela  TB_AVALIACAO_CURSO' 
;

COMMENT ON COLUMN RL_AVALIACAO_CURSO.ID_INSCRICAO_CURSO IS 'Chave primária da tabela  TB_INSCRICAO_CURSO' 
;

COMMENT ON COLUMN RL_AVALIACAO_CURSO.DT_AVALIACAO IS 'Data da avaliação' 
;

COMMENT ON COLUMN RL_AVALIACAO_CURSO.VL_NOTA IS 'A ultima nota que o aluno realizou da avaliação' 
;

COMMENT ON COLUMN RL_AVALIACAO_CURSO.QT_TENTATIVAS IS 'Quantidade de tentativas que o aluno já realizou' 
;

COMMENT ON TABLE RL_AVALIACAO_QUESTAO IS 'Tabela responsável por armazenar as questões respondidas por um aluno.'
;

COMMENT ON COLUMN RL_AVALIACAO_QUESTAO.ID_AVALIACAO_QUESTAO IS 'Chave primária da tabela  ' 
;

COMMENT ON COLUMN RL_AVALIACAO_QUESTAO.ID_AVALIACAO_CURSO IS 'Chave primária da tabela  TB_AVALIACAO_CURSO' 
;

COMMENT ON COLUMN RL_AVALIACAO_QUESTAO.ID_QUESTAO IS 'Chave primária da tabela  TB_QUESTAO' 
;

COMMENT ON COLUMN RL_AVALIACAO_QUESTAO.VL_NOTA IS 'Nota da questão ' 
;

COMMENT ON TABLE RL_AVISO_ARQUIVO IS 'Tabela responsável por fazer a ligação do aviso com o arquivo.'
;

COMMENT ON COLUMN RL_AVISO_ARQUIVO.ID_AVISO_ARQUIVO IS 'Chave primária da tabela' 
;

COMMENT ON COLUMN RL_AVISO_ARQUIVO.ID_AVISO IS 'Chave primária da tabela TB_AVISO ' 
;

COMMENT ON COLUMN RL_AVISO_ARQUIVO.ID_ARQUIVO IS 'Chave primária da tabela TB_ARQUIVO' 
;

COMMENT ON TABLE RL_CONTA_CURSO_FAVORITO IS 'Tabela responsável por guardar os cursos favoritos de um aluno.
 '
;

COMMENT ON COLUMN RL_CONTA_CURSO_FAVORITO.ID_CONTA_CURSO_FAVORITO IS 'Chave primária da tabela de relacionamento RL_CONTA_CURSO_FAVORITO' 
;

COMMENT ON COLUMN RL_CONTA_CURSO_FAVORITO.ID_CURSO IS 'Chave estrangeira da tabela TB_CURSO' 
;

COMMENT ON COLUMN RL_CONTA_CURSO_FAVORITO.ID_CONTA IS 'Chave estramgeira a tabela TB_CONTA' 
;
COMMENT ON TABLE RL_CURSO_CONTA IS 'Tabela responsável por armazenar quem são os mantenedores de um curso. São os mantenedores do curso que podem editar um curso já criado.
'
;

COMMENT ON COLUMN RL_CURSO_CONTA.ID_CURSO_CONTA IS 'Chave primária da tabela ' 
;

COMMENT ON COLUMN RL_CURSO_CONTA.ID_CONTA IS 'Chave primária da tabela TB_CONTA' 
;

COMMENT ON COLUMN RL_CURSO_CONTA.ID_CURSO IS 'Chave primária da tabela TB_CURSO' 
;

COMMENT ON COLUMN RL_CURSO_CONTA.DT_CADASTRO IS 'Data de Cadastro' 
;

COMMENT ON TABLE RL_CURSO_TIPOLOGIA IS 'Tabala que guarda a associação de um curso a uma tipologia.
 '
;

COMMENT ON COLUMN RL_CURSO_TIPOLOGIA.ID_CURSO_TIPOLOGIA IS 'Chave primária da tabela' 
;

COMMENT ON COLUMN RL_CURSO_TIPOLOGIA.ID_TIPOLOGIA_CURSO IS 'Chave primária da tabela TB_TIPOLOGIA_CURSO' 
;

COMMENT ON COLUMN RL_CURSO_TIPOLOGIA.ID_CURSO IS 'Chave primária da tabela TB_CURSO' 
;

COMMENT ON TABLE RL_QUEMSOMOS_BLOCO_ARQUIVO IS 'Guarda os arquivos contidos em uma pagina da seção do Quem Somos.'
;

COMMENT ON COLUMN RL_QUEMSOMOS_BLOCO_ARQUIVO.ID_ARQUIVO IS 'Chave primária da tabela TB_ARQUIVO' 
;

COMMENT ON COLUMN RL_QUEMSOMOS_BLOCO_ARQUIVO.ID_QUEMSOMOS_BLOCO IS 'Chave primária da tabela TB_QUEMSOMOS_BLOCO' 
;

COMMENT ON TABLE RL_TRILHA_APRENDIZ_TIPOLOGIA IS 'Tabela que associa a tilha de aprendizagem a topoligia do curso.'
;

COMMENT ON COLUMN RL_TRILHA_APRENDIZ_TIPOLOGIA.ID_TRILHA_APRENDIZ_TIPOLOGIA IS 'Chave primária da tabela ' 
;

COMMENT ON COLUMN RL_TRILHA_APRENDIZ_TIPOLOGIA.ID_TRILHA_APRENDIZAGEM IS 'Chave primária da tabela TB_TRILHA_APRENDIZAGEM' 
;

COMMENT ON COLUMN RL_TRILHA_APRENDIZ_TIPOLOGIA.ID_TIPOLOGIA_CURSO IS 'Chave primária da tabela TB_TIPOLOGIA_CURSO' 
;

COMMENT ON TABLE RL_TRILHAAPRENDIZADO_ARQUIVO IS 'Tabela que associa os arquivos a  tilha de aprendizagem.'
;

COMMENT ON COLUMN RL_TRILHAAPRENDIZADO_ARQUIVO.ID_TRILHAAPRENDIZADO_ARQUIVO IS 'Chave primária da tabela' 
;

COMMENT ON COLUMN RL_TRILHAAPRENDIZADO_ARQUIVO.ID_TRILHA_APRENDIZAGEM IS 'Chave primária da tabela TB_TRILHA_APRENDIZAGEM' 
;

COMMENT ON COLUMN RL_TRILHAAPRENDIZADO_ARQUIVO.ID_ARQUIVO IS 'Chave primária da tabela TB_ARQUIVO' 
;

COMMENT ON TABLE TB_ARQUIVO IS 'Tabela responsável por armazenar todos os arquivos utilizados no sistema, imagem, pdf, ppt, etc.'
;

COMMENT ON COLUMN TB_ARQUIVO.ID_ARQUIVO IS 'Chave primária da tabela ' 
;

COMMENT ON COLUMN TB_ARQUIVO.NM_ARQUIVO IS 'Nome do arquivo' 
;

COMMENT ON COLUMN TB_ARQUIVO.DS_ARQUIVO_BLOB IS 'Conteúdo do arquivo' 
;

COMMENT ON COLUMN TB_ARQUIVO.TP_ARQUIVO IS 'Tipo de arquivo: 1 - "Imagem",  2 -  "Vídeo", 5 -  "Texto", 3 -  "Documento",  4 -  "Áudio";' 
;

COMMENT ON COLUMN TB_ARQUIVO.FL_TEMPORARIO IS 'Indica se o arquivo é temporário:( S - Sim, N - Não)' 
;

COMMENT ON COLUMN TB_ARQUIVO.VL_TAMANHO_ARQUIVO IS 'Tamanho do arquivo.' 
;

COMMENT ON COLUMN TB_ARQUIVO.DS_CONTENT_TYPE IS 'Identifica o tipo de mídia de um arquivo ' 
;

COMMENT ON TABLE TB_AULA IS 'Tabela responsável por armazenar as aulas de um módulo.'
;

COMMENT ON COLUMN TB_AULA.ID_AULA IS 'Chave primária ' 
;

COMMENT ON COLUMN TB_AULA.ID_MODULO IS 'Chave primária da tabela TB_MODULO' 
;

COMMENT ON COLUMN TB_AULA.NM_TITULO IS 'Titulo da aula' 
;

COMMENT ON COLUMN TB_AULA.DS_HORARIO_INICIO IS 'Horário de Início da aula' 
;

COMMENT ON COLUMN TB_AULA.DS_HORARIO_FIM IS 'Horário de Fim da aula' 
;

COMMENT ON COLUMN TB_AULA.DT_INICIO_AULA IS 'Data de início da aula' 
;

COMMENT ON COLUMN TB_AULA.DS_AULA IS 'Descrição da aula' 
;

COMMENT ON COLUMN TB_AULA.FL_PUBLICADO IS 'Indica se  a aula foi publicada:( S - Sim, N - Não)' 
;

COMMENT ON COLUMN TB_AULA.DT_CADASTRO IS 'Data de Cadastro' 
;

COMMENT ON COLUMN TB_AULA.DT_ATUALIZACAO IS 'Data de atualzação ' 
;

COMMENT ON COLUMN TB_AULA.NR_ORDENACAO IS 'Numero que identifica a ordem que as aulas devem ser apresentadas' 
;

COMMENT ON TABLE TB_AULA_CONTEUDO IS 'Tabela responsável por armazenar o conteudo de uma aula.'
;

COMMENT ON COLUMN TB_AULA_CONTEUDO.ID_AULA_CONTEUDO IS 'Chave primária' 
;

COMMENT ON COLUMN TB_AULA_CONTEUDO.ID_AULA IS 'Chave primária da tabela TB_AULA' 
;

COMMENT ON COLUMN TB_AULA_CONTEUDO.ID_ARQUIVO IS 'Chave primária da tabela TB_ARQUIVO' 
;

COMMENT ON COLUMN TB_AULA_CONTEUDO.TP_TIPO_CONTEUDO IS 'Tipo de conteúdo aula: 1 - "Conteudo", 2 - "Imagem", 3 - "Material Apoio", 4 - "Upload PPTX";' 
;

COMMENT ON COLUMN TB_AULA_CONTEUDO.DT_CADASTRO IS 'Data de cadastro' 
;

COMMENT ON COLUMN TB_AULA_CONTEUDO.DT_ATUALIZACAO IS 'Data de atualização' 
;

COMMENT ON TABLE TB_AVALIACAO IS 'Tabela responsável por armazenar as avaliações de um curso cadastradas no sistema.'
;

COMMENT ON COLUMN TB_AVALIACAO.ID_AVALIACAO IS 'Chave primária' 
;

COMMENT ON COLUMN TB_AVALIACAO.ID_MODULO IS 'Chave primária da tabela TB_MODULO' 
;

COMMENT ON COLUMN TB_AVALIACAO.NM_AVALIACAO IS 'Nome da avaliação' 
;

COMMENT ON COLUMN TB_AVALIACAO.QT_TENTATIVAS IS 'Quantidade de tentativas que um aluno pode realizar a avaliação' 
;

COMMENT ON COLUMN TB_AVALIACAO.QT_TEMPO_FINALIZAR IS 'Quantidade de tempo em minutos que um aluno tem para realizar uma avaliação' 
;

COMMENT ON COLUMN TB_AVALIACAO.FL_RANDOMIZAR_QUESTOES IS 'Indica se é para randamizar as questão :( S - Sim, N - Não)' 
;

COMMENT ON COLUMN TB_AVALIACAO.FL_PUBLICADO IS 'Indica se a avaliação foi plublicada:( S - Sim, N - Não)' 
;

COMMENT ON COLUMN TB_AVALIACAO.DT_CRIACAO IS 'Data de criação' 
;

COMMENT ON COLUMN TB_AVALIACAO.DT_ATUALIZACAO IS 'Data de atualização' 
;

COMMENT ON COLUMN TB_AVALIACAO.NR_ORDENACAO IS 'Número que identifica a ordem que as avaliações devem ser apresentadas' 
;

COMMENT ON TABLE TB_AVALIACAO_CURSO IS 'Tabela que armazena a avaliação final do usuário para o curso.'
;

COMMENT ON COLUMN TB_AVALIACAO_CURSO.ID_AVALIACAO_CURSO IS 'Chave primária' 
;

COMMENT ON COLUMN TB_AVALIACAO_CURSO.ID_INSCRICAO_CURSO IS 'Chave primária da tabela TB_INSCRICAO_CURSO' 
;

COMMENT ON COLUMN TB_AVALIACAO_CURSO.DT_AVALIACAO IS 'Data da avaliação' 
;

COMMENT ON COLUMN TB_AVALIACAO_CURSO.DS_AVALIACAO IS 'Descrição da avaliação' 
;

COMMENT ON TABLE TB_AVISO IS 'Tabela responsável por armazenar os avisos.'
;

COMMENT ON COLUMN TB_AVISO.ID_AVISO IS 'Chave primária' 
;

COMMENT ON COLUMN TB_AVISO.DS_TITULO IS 'Título do aviso' 
;

COMMENT ON COLUMN TB_AVISO.DS_DESCRICAO IS 'Descrição do aviso' 
;

COMMENT ON COLUMN TB_AVISO.FL_PUBLICADO IS 'Indica se o aviso foi plublicado:( S - Sim, N - Não)' 
;

COMMENT ON COLUMN TB_AVISO.NR_ORDENACAO IS 'Numero que identifica a ordem que os avisos devem ser apresentados' 
;

COMMENT ON COLUMN TB_AVISO.DT_CRIACAO IS 'Data de criação' 
;

COMMENT ON COLUMN TB_AVISO.DT_ATUALIZACAO IS 'Data de atualização' 
;

COMMENT ON COLUMN TB_AVISO.DT_PUBLICACAO IS 'Data de plublicação do aviso' 
;

COMMENT ON TABLE TB_CONTA IS 'Tabela responsável por armazenar as contas dos usuários no portal.'
;

COMMENT ON COLUMN TB_CONTA.ID_CONTA IS 'Chave primária da tabela TB_CONTA' 
;

COMMENT ON COLUMN TB_CONTA.NR_CPF IS 'CPF do usuário' 
;

COMMENT ON COLUMN TB_CONTA.NM_USUARIO IS 'Nome do usuário' 
;

COMMENT ON COLUMN TB_CONTA.EM_USUARIO IS 'E-mail usuário' 
;

COMMENT ON COLUMN TB_CONTA.NR_TELEFONE IS 'Número do Telefone do Usuario' 
;

COMMENT ON COLUMN TB_CONTA.SG_UF_ORGAO IS 'SG do orgão/entidade' 
;

COMMENT ON COLUMN TB_CONTA.DS_CIDADE IS 'Cidade do usuário' 
;

COMMENT ON COLUMN TB_CONTA.DS_PAIS IS 'País do usuário' 
;

COMMENT ON COLUMN TB_CONTA.DS_ORGAO IS 'Descrição do orgão/entidade' 
;

COMMENT ON COLUMN TB_CONTA.DT_NASCIMENTO IS 'Data de nascimento do usuario' 
;

COMMENT ON COLUMN TB_CONTA.TP_ESCOLARIDADE IS 'Nível de escolaridade: 	1-"Elementar", 2-"Fundamental",3-"Médio",4-"Médio Técnico",5-"Superior",6-"Pós-graduação",7-"Mestrado",8-"Doutorado",9-"Pós-doutorado";' 
;

COMMENT ON COLUMN TB_CONTA.TP_VINCULO IS 'Tipo de vínculo do usuário: 1-"Servidor Público", 2-"Empregado Público", 3-"Contratado Temporário", 4-"Militar", 5-"Cargo comissionado", 6-"Outro vínculo com serviço público", 7-"Sem vínculo com serviço público";' 
;

COMMENT ON COLUMN TB_CONTA.TP_GENERO IS 'Genêro do usuario: 1-"Masculino", 2-"Feminino", 3-"Transgênero", 4-"Não binário", 5-"Outro";' 
;

COMMENT ON COLUMN TB_CONTA.TP_ESFERA IS 'Tipo de esfera: Federal, Estadual, Municipal, Distrital ' 
;

COMMENT ON COLUMN TB_CONTA.TP_PODER IS 'Tipo de Poder: Executivo, Legislativo, Judiciário' 
;

COMMENT ON COLUMN TB_CONTA.FL_FUNCAO_COMISSIONADA IS 'Flag informando se a função do usário é comissionada:( S - Sim, N - Não)' 
;

COMMENT ON COLUMN TB_CONTA.DS_FUNCAO_COMISSIONADA IS 'Descrição da função comissionada' 
;

COMMENT ON COLUMN TB_CONTA.ID_KEYCLOAK IS 'ID do usuário no KEYCLOAK' 
;

COMMENT ON COLUMN TB_CONTA.DT_CADASTRO IS 'Data de cadastro da conta' 
;

COMMENT ON COLUMN TB_CONTA.FL_HABILITADO IS 'Indica se a conta esta habilitada: ( S - Sim, N - Não)' 
;

COMMENT ON TABLE TB_CONTA_PERFIL IS 'Tabela responsável por armazenar o relacionamento dos perfis das contas com os usuários no portal.'
;

COMMENT ON COLUMN TB_CONTA_PERFIL.ID_CONTA_PERFIL IS 'Chave primária' 
;

COMMENT ON COLUMN TB_CONTA_PERFIL.ID_CONTA IS 'Chave estrangeira da tabela TB_CONTA' 
;

COMMENT ON COLUMN TB_CONTA_PERFIL.ID_KEYCLOAK IS 'ID do perfil  no KEYCLOAK' 
;

COMMENT ON COLUMN TB_CONTA_PERFIL.TP_STATUS_PERFIL IS 'Tipo Status do Perfil: Aprovado, Reprovado e Pendente' 
;

COMMENT ON COLUMN TB_CONTA_PERFIL.DT_STATUS IS 'Data da alteração do statatus' 
;

COMMENT ON COLUMN TB_CONTA_PERFIL.FL_HABILITADO IS 'Indica se o perfil esta habilitado (S - Sim, N - Nao)' 
;

COMMENT ON COLUMN TB_CONTA_PERFIL.DT_HABILITADO IS 'Data da habilitação e dasablitação do perfil' 
;

COMMENT ON COLUMN TB_CONTA_PERFIL.DS_MOTIVO_REJEICAO IS 'Descrição do motivo da rejeição' 
;

COMMENT ON COLUMN TB_CONTA_PERFIL.DT_APROVACAO IS 'Data de aprovacao do perfil' 
;

COMMENT ON COLUMN TB_CONTA_PERFIL.DT_REPROVACAO IS 'Data de reprovacao do perfil' 
;

COMMENT ON COLUMN TB_CONTA_PERFIL.DT_CADASTRO IS 'Data de cadastro do perfil' 
;

COMMENT ON TABLE TB_CURSO IS 'Tabela que mantém dados principais do curso'
;

COMMENT ON COLUMN TB_CURSO.ID_CURSO IS 'Número sequencial identificador do curso' 
;

COMMENT ON COLUMN TB_CURSO.NM_TITULO_CURSO IS 'Título do curso' 
;

COMMENT ON COLUMN TB_CURSO.QT_CARGA_HORARIA IS 'Indica o número de horas corresponde a carga horária do curso' 
;

COMMENT ON COLUMN TB_CURSO.QT_PRAZO_CONCLUSAO IS 'Número de dias correspondente ao prazo de conclusão do curso' 
;

COMMENT ON COLUMN TB_CURSO.IN_TIPO_INSCRICAO IS 'Indica quem pode se inscrever no curso(1 - Qualquer Aluno, 2 - Somente Servidores Estaduais do RJ, 3 - Aprovação Individual' 
;

COMMENT ON COLUMN TB_CURSO.FL_SUSPENCAO_ABANDONO IS 'Indica se o aluno pode ser suspenso do curso por abandono(S - Sim, N - Não)' 
;

COMMENT ON COLUMN TB_CURSO.FL_PUBLICADO IS 'Indica se o curso está publicado(S - Sim, N - Não)' 
;

COMMENT ON COLUMN TB_CURSO.ID_ARQUIVO_IMAGEM_CAPA IS 'Chave estrangeira com a tabela TB_ARQUIVO que contém a imagem para capa do curso' 
;

COMMENT ON COLUMN TB_CURSO.QT_PERIODO_CANCELAMENTO IS 'Determina a quantidade de dias para cancelamento' 
;

COMMENT ON COLUMN TB_CURSO.QT_VAGAS IS 'Quantidade de vagas do curso' 
;

COMMENT ON COLUMN TB_CURSO.DT_CADASTRO IS 'Data de cadastro' 
;

COMMENT ON COLUMN TB_CURSO.DT_ATUALIZACAO IS 'Data de atualização' 
;

COMMENT ON COLUMN TB_CURSO.DS_CURSO IS 'Descição do curso' 
;

COMMENT ON COLUMN TB_CURSO.DS_CONTEUDO IS 'Conteúdo do curso' 
;

COMMENT ON COLUMN TB_CURSO.ST_CURSO IS 'Indica o estado atual do curso:  Aberto, Em Breve, Encerrado.' 
;

COMMENT ON COLUMN TB_CURSO.IN_MODALIDADE IS 'Indica  de qual modalidade o curso faz parte, presencial, hibrido ou Online.' 
;

COMMENT ON COLUMN TB_CURSO.ID_CONTA_CRIADOR IS 'Id da conta do criador do curso' 
;

COMMENT ON TABLE TB_FEEDBACK_CURSO IS 'Tabela que armazena a avaliação final do usuário sobre o curso.'
;

COMMENT ON COLUMN TB_FEEDBACK_CURSO.ID_FEEDBACK_CURSO IS 'Chave primária' 
;

COMMENT ON COLUMN TB_FEEDBACK_CURSO.ID_INSCRICAO_CURSO IS 'Chave primária da tabela TB_INSCRICAO_CURSO' 
;

COMMENT ON COLUMN TB_FEEDBACK_CURSO.DT_AVALIACAO IS 'Data de avaliação' 
;

COMMENT ON COLUMN TB_FEEDBACK_CURSO.DS_AVALIACAO IS 'Descrição da avaliação' 
;

COMMENT ON COLUMN TB_FEEDBACK_CURSO.VL_NOTA IS 'Nota do curso' 
;

COMMENT ON TABLE TB_FEEDBACK_NOTA IS 'Tebela responsável por armazenar a nota para um item de avaliação'
;

COMMENT ON COLUMN TB_FEEDBACK_NOTA.ID_FEEDBACK_NOTA IS 'Chave primária' 
;

COMMENT ON COLUMN TB_FEEDBACK_NOTA.NR_TIPO IS 'Representa o tipo do feedback, exemplo, Conteúdo apresentado, Forma de apresentação, Carga Horária.' 
;

COMMENT ON COLUMN TB_FEEDBACK_NOTA.VL_NOTA IS 'Valor da nota' 
;

COMMENT ON COLUMN TB_FEEDBACK_NOTA.ID_FEEDBACK_CURSO IS 'Chave primária da tabela TB_FEEDBACK_CURSO' 
;

COMMENT ON TABLE TB_INSCRICAO_CURSO IS 'Tabela responsável por armazenar as inscrições  de um curso cadastradas no sistema.'
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.ID_INSCRICAO_CURSO IS 'Chave primária' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.ID_CONTA IS 'Chave primária da tabela TB_CURSO' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.ID_TURMA IS 'Chave primária da tabela TB_TURMA' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.DT_INSCRICAO IS 'Data da inscrição.' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.DT_ATUALIZACAO IS 'Data da atualização' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.DT_CANCELAMENTO IS 'Data do cancelamento' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.ST_INSCRICAO IS 'Situação da inscrição: 0 - Pendente, 1- Aprovada, 2 - Rejeitada' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.DT_INICIO IS 'Data de Inicio' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.ST_ANDAMENTO IS 'Indica o andamento do curso: 0- Não iniciado, 1- Iniciado, 2- Em andamento, 3- Concluído' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.ST_MOTIVO_CANCELAMENTO IS '1, Me inscrevi por engano
2. Estou sem tempo para concluir as atividades nesse momento
3, Não atendeu minhas expectativas
4, Não trabalho mais na área de gestão de pessoas
5, Outro motivo' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.NU_INSCRICAO IS 'Número da inscrição ' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.ST_CANCELAMENTO_ADM IS 'Cancelamento efetuada pelo administrador' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.ID_CONTA_ADM IS 'ID da conta de administrador que fez a inscrição' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.ID_ULTIMO_ANDAMENTO IS 'Id do ultimo andamento na tabela RL_ANDAMENTO_CURSO' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.DT_CONCLUSAO IS 'Data de conclusão do curso' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.DT_EMISSAO IS 'Data de emissão do certificado' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.NR_CONTROLE IS 'Numero de controle gerado na emissão do certificado' 
;

COMMENT ON COLUMN TB_INSCRICAO_CURSO.VL_NOTA_FINAL IS 'Nota final do curso' 
;

COMMENT ON TABLE TB_MODULO IS 'Tabela responsável por armazenar os módulos de um curso.'
;

COMMENT ON COLUMN TB_MODULO.ID_MODULO IS 'Chave primária da tabela TB_MODULO' 
;

COMMENT ON COLUMN TB_MODULO.ID_CURSO IS 'Chave estrangeira da tabela TB_CURSO' 
;

COMMENT ON COLUMN TB_MODULO.NM_TITULO IS 'Título do módulo' 
;

COMMENT ON COLUMN TB_MODULO.DS_LOCAL IS 'Local do módulo' 
;

COMMENT ON COLUMN TB_MODULO.FL_PUBLICADO IS 'Indica se o módulo está publicado: (S-Sim, N-Não)' 
;

COMMENT ON COLUMN TB_MODULO.DS_MODULO IS 'Descrição do módulo' 
;

COMMENT ON COLUMN TB_MODULO.DS_OUTRAS_INFORMACOES IS 'Outras informações do módulo.' 
;

COMMENT ON COLUMN TB_MODULO.NR_ORDENACAO IS 'Numero que identifica a ordem que os modulos  devem ser apresentados' 
;

COMMENT ON TABLE TB_MODULO_CONTEUDO IS 'Tabela responsável por armazenar os arquivos da secão ''conteudos'' de um módulo.'
;

COMMENT ON COLUMN TB_MODULO_CONTEUDO.ID_MODULO IS 'Chave estrangeira da tabela tb_modulo' 
;

COMMENT ON COLUMN TB_MODULO_CONTEUDO.ID_ARQUIVO IS 'Chave estrangeira da tabela tb_arquivo' 
;

COMMENT ON COLUMN TB_MODULO_CONTEUDO.ID_MODULO_CONTEUDO IS 'Chave primária da tabela tb_modulo_conteudo' 
;

COMMENT ON COLUMN TB_MODULO_CONTEUDO.DT_CADASTRO IS 'Data casdastro' 
;

COMMENT ON COLUMN TB_MODULO_CONTEUDO.DT_ATUALIZACAO IS 'Data da atualizacao.' 
;

COMMENT ON COLUMN TB_MODULO_CONTEUDO.TP_TIPO_CONTEUDO IS 'Tipo de conteudo do modolo:   1 -  "Conteudo",2 - "Imagem",3 - "Material Apoio";' 
;

COMMENT ON TABLE TB_MODULO_LINKS_CONTEUDO IS 'Tabela responsável por armazenar os links da seção conteúdo de um modulo.'
;

COMMENT ON COLUMN TB_MODULO_LINKS_CONTEUDO.ID_MODULO_LINKS_CONTEUDO IS 'Chave primária' 
;

COMMENT ON COLUMN TB_MODULO_LINKS_CONTEUDO.ID_MODULO IS 'Chave primária da tabela TB_MODULO' 
;

COMMENT ON COLUMN TB_MODULO_LINKS_CONTEUDO.NM_LINK IS 'Nome do link do conteudo do módulo' 
;

COMMENT ON COLUMN TB_MODULO_LINKS_CONTEUDO.UR_LINK IS 'Url do link do conteudo do módulo' 
;

COMMENT ON TABLE TB_MODULO_LINKS_MTRL_APOIO IS 'Tabela responsável por armazenar os links da seção material de apoio de um modulo.'
;

COMMENT ON COLUMN TB_MODULO_LINKS_MTRL_APOIO.ID_MODULO_LINKS_MTRL_APOIO IS 'Cheve primária' 
;

COMMENT ON COLUMN TB_MODULO_LINKS_MTRL_APOIO.ID_MODULO IS 'Chave primeria da tabela TB_MODULO ' 
;

COMMENT ON COLUMN TB_MODULO_LINKS_MTRL_APOIO.NM_LINK IS 'Nome do link do material de opoio' 
;

COMMENT ON COLUMN TB_MODULO_LINKS_MTRL_APOIO.UR_LINK IS 'Url do link do material de opoio' 
;

COMMENT ON TABLE TB_NUMERO_INSCRICAO IS 'Tebela responsável por guarda o numero gerarado de controle da inscrição.'
;

COMMENT ON COLUMN TB_NUMERO_INSCRICAO.NU_ANO IS 'Chave primária ( Ano correnta da inscrição)' 
;

COMMENT ON COLUMN TB_NUMERO_INSCRICAO.NU_INSCRICAO IS 'Numero sequencial utilizado pra gerar o numero de controle da inscrição' 
;

COMMENT ON TABLE TB_PARAMETRO IS 'Tabela de parametros do sistema.'
;

COMMENT ON COLUMN TB_PARAMETRO.SG_PARAMETRO IS 'Sigla identificadora do parâmetro' 
;

COMMENT ON COLUMN TB_PARAMETRO.DS_PARAMETRO IS 'Descrição do parâmetro' 
;

COMMENT ON COLUMN TB_PARAMETRO.VR_PARAMETRO IS 'Valor do parâmetro' 
;

COMMENT ON COLUMN TB_PARAMETRO.DT_ATUALIZACAO IS 'Data de atualização dos parâmetros' 
;

COMMENT ON COLUMN TB_PARAMETRO.NM_USUARIO_ATUALIZACAO IS 'Nome do usuário que atualizou os parâmetros' 
;

COMMENT ON COLUMN TB_PARAMETRO.VR_PARAMETRO_PADRAO IS 'Valor padrão do parâmetro de configuração' 
;

COMMENT ON TABLE TB_PERFIL_LOGADO IS 'Tabela que armazena o último perfil logado da conta do usuário.'
;

COMMENT ON COLUMN TB_PERFIL_LOGADO.ID_CONTA IS 'Id da conta' 
;

COMMENT ON COLUMN TB_PERFIL_LOGADO.ID_PERFIL_KEYCLOAK IS 'ID do perfil  no KEYCLOAK' 
;

COMMENT ON TABLE TB_PERGUNTA_FREQUENTE IS 'Tabela responsável por armazenar as perguntas frequentes.'
;

COMMENT ON COLUMN TB_PERGUNTA_FREQUENTE.ID_PERGUNTA_FREQUENTE IS 'Chave primária' 
;

COMMENT ON COLUMN TB_PERGUNTA_FREQUENTE.DS_PERGUNTA IS 'Descrição da pergunta' 
;

COMMENT ON COLUMN TB_PERGUNTA_FREQUENTE.DS_RESPOSTA IS 'Descrição da resposta' 
;

COMMENT ON COLUMN TB_PERGUNTA_FREQUENTE.FL_PUBLICADO IS 'Indica se a pergunta foi  publicada (S - Sim, N - NÃ£o)' 
;

COMMENT ON COLUMN TB_PERGUNTA_FREQUENTE.NR_ORDENACAO IS 'Numero que identifica a ordem que perguntas frequentes devem ser apresentadas' 
;

COMMENT ON COLUMN TB_PERGUNTA_FREQUENTE.DT_CRIACAO IS 'Data da criação' 
;

COMMENT ON COLUMN TB_PERGUNTA_FREQUENTE.DT_ATUALIZACAO IS 'Data da atualização' 
;

COMMENT ON TABLE TB_QUEMSOMOS IS 'Tabela responsável por armazenar um registro de quem somos que será listado na Home do portal.'
;

COMMENT ON COLUMN TB_QUEMSOMOS.ID_QUEMSOMOS IS 'Chave primária' 
;

COMMENT ON COLUMN TB_QUEMSOMOS.FL_PUBLICADO IS 'Indica se o módulo está publicado: (S-Sim, N-Não)' 
;

COMMENT ON COLUMN TB_QUEMSOMOS.NR_ORDENACAO IS 'Numero que identifica a ordem que os Quem somos  devem ser apresentados' 
;

COMMENT ON COLUMN TB_QUEMSOMOS.DT_CRIACAO IS 'Data da criação' 
;

COMMENT ON COLUMN TB_QUEMSOMOS.DT_ATUALIZACAO IS 'Data da atualização' 
;

COMMENT ON COLUMN TB_QUEMSOMOS.NM_TITULO IS 'Título do Quem somos' 
;

COMMENT ON COLUMN TB_QUEMSOMOS.DS_DESCRICAO IS 'Descrição do Quem somos' 
;

COMMENT ON TABLE TB_QUEMSOMOS_BLOCO IS 'Tabela responsável por armazenar os blocos de conteúdo do tema Quem somos, que será listado na home do sistema.'
;

COMMENT ON COLUMN TB_QUEMSOMOS_BLOCO.ID_QUEMSOMOS_BLOCO IS 'Chave primária' 
;

COMMENT ON COLUMN TB_QUEMSOMOS_BLOCO.ID_QUEMSOMOS IS 'Chave primária da tabela TB_QUEMSOMOS' 
;

COMMENT ON COLUMN TB_QUEMSOMOS_BLOCO.NM_TITULO IS 'Título do bloco' 
;

COMMENT ON COLUMN TB_QUEMSOMOS_BLOCO.DS_DESCRICAO IS 'Descrição do bloco' 
;

COMMENT ON COLUMN TB_QUEMSOMOS_BLOCO.TP_TIPO_CONTEUDO IS 'Tipo de conteúdo aula: 1 - "Conteudo", 2 - "Imagem", 3 - "Material Apoio", 4 - "Upload PPTX";' 
;

COMMENT ON COLUMN TB_QUEMSOMOS_BLOCO.NR_ORDENACAO IS 'Numero que identifica a ordem que os blocos   devem ser apresentados' 
;

COMMENT ON COLUMN TB_QUEMSOMOS_BLOCO.FL_PUBLICADO IS 'Indica se o bloco  está publicado: (S-Sim, N-Não)' 
;

COMMENT ON COLUMN TB_QUEMSOMOS_BLOCO.FL_EXIBIR_NA_PAGINA IS 'Indica se o bloco deve ser exibido na pagina: (S-Sim, N-Não)' 
;

COMMENT ON TABLE TB_QUESTAO IS 'Tabela responsável por armazenar as questões que serão utilizadas em uma avaliação'
;

COMMENT ON COLUMN TB_QUESTAO.ID_QUESTAO IS 'Chave primária' 
;

COMMENT ON COLUMN TB_QUESTAO.ID_AVALIACAO IS 'Chave primária da tabela TB_AVALIACAO' 
;

COMMENT ON COLUMN TB_QUESTAO.DS_QUESTAO IS 'Descrição da questão' 
;

COMMENT ON COLUMN TB_QUESTAO.VL_NOTA IS 'Valor da nota da questão' 
;

COMMENT ON COLUMN TB_QUESTAO.FL_RESPOSTA IS 'Indica se questão está publicada: (S-Sim, N-Não)' 
;

COMMENT ON COLUMN TB_QUESTAO.DT_CRIACAO IS 'Data de criação' 
;

COMMENT ON COLUMN TB_QUESTAO.DT_ATUALIZACAO IS 'Data de atualização' 
;

COMMENT ON TABLE TB_TIPOLOGIA_CURSO IS 'Tabela responsável por armazenar as tipologias dos cursos.'
;

COMMENT ON COLUMN TB_TIPOLOGIA_CURSO.ID_TIPOLOGIA_CURSO IS 'Chave primária' 
;

COMMENT ON COLUMN TB_TIPOLOGIA_CURSO.DS_TITULO IS 'Título da tipologia' 
;

COMMENT ON COLUMN TB_TIPOLOGIA_CURSO.DS_DESCRICAO IS 'Descrição da tipologia' 
;

COMMENT ON COLUMN TB_TIPOLOGIA_CURSO.FL_PUBLICADO IS 'Indica se a pergunta está publicada (S - Sim, N - Não)' 
;

COMMENT ON COLUMN TB_TIPOLOGIA_CURSO.NR_ORDENACAO IS 'Numero que identifica a ordem das tipologias devem ser apresentadas' 
;

COMMENT ON COLUMN TB_TIPOLOGIA_CURSO.DT_CRIACAO IS 'Data de criação da tipologia do curso' 
;

COMMENT ON COLUMN TB_TIPOLOGIA_CURSO.DT_ATUALIZACAO IS 'Data de atualização da tipologia do curso' 
;

COMMENT ON TABLE TB_TRILHA_APRENDIZAGEM IS 'Tabela responsável por armazenar as trilhas de aprendizagem.'
;

COMMENT ON COLUMN TB_TRILHA_APRENDIZAGEM.ID_TRILHA_APRENDIZAGEM IS 'Chave primária' 
;

COMMENT ON COLUMN TB_TRILHA_APRENDIZAGEM.DS_TITULO IS 'Título da  trilha de aprendizagem ' 
;

COMMENT ON COLUMN TB_TRILHA_APRENDIZAGEM.DS_DESCRICAO IS 'Descrição da trilha de aprendizagem ' 
;

COMMENT ON COLUMN TB_TRILHA_APRENDIZAGEM.FL_PUBLICADO IS 'Indica se a trilha está publicada:  (S - Sim, N - Não)' 
;

COMMENT ON COLUMN TB_TRILHA_APRENDIZAGEM.NR_ORDENACAO IS 'Numero que identifica a ordem que a trilha de aprededizagem  devem ser apresentados' 
;

COMMENT ON COLUMN TB_TRILHA_APRENDIZAGEM.DT_CRIACAO IS 'Data de criação ' 
;

COMMENT ON COLUMN TB_TRILHA_APRENDIZAGEM.DT_ATUALIZACAO IS 'Data de atualização' 
;

COMMENT ON COLUMN TB_TRILHA_APRENDIZAGEM.ID_ARQUIVO IS 'Chave para o arquivo de imagem do card.' 
;

COMMENT ON TABLE TB_TURMA IS 'Tabela responsável pelo cadastro das Turmas de um curso.'
;

COMMENT ON COLUMN TB_TURMA.ID_TURMA IS 'Chave Primária ' 
;

COMMENT ON COLUMN TB_TURMA.ID_CURSO IS 'Chave estrangeira da tabela TB_CURSO' 
;

COMMENT ON COLUMN TB_TURMA.DT_INICIO_TURMA IS 'Data início das aulas da turma' 
;

COMMENT ON COLUMN TB_TURMA.DT_FIM_TURMA IS 'Data fim das aulas da turma' 
;

COMMENT ON COLUMN TB_TURMA.DS_LOCAL IS 'Local onde será ministrada as aulas da turma(link zoom, google meet, teams)' 
;

COMMENT ON COLUMN TB_TURMA.FL_INDETERMINADO IS 'Determina se o tempo do curso será indeterminado ou com limite de tempo(S-Sim, N-Não)' 
;

COMMENT ON COLUMN TB_TURMA.DT_CADASTRO IS 'Data de cadastro' 
;

COMMENT ON COLUMN TB_TURMA.DT_ATUALIZACAO IS 'Data de atualização' 
;

COMMENT ON COLUMN TB_TURMA.ST_INSCRICAO_TURMA IS 'Situação da turma: 0. em breve. 1. aberto, 2. encerrado' 
;

COMMENT ON COLUMN TB_TURMA.QT_VAGAS IS 'Quantidade de vagas oferecidas na turma' 
;


