package br.gov.rj.pcapacitacao.config.messages;

public enum MessageKeyEnum {

	/**
	 * MSG01 – Permissão do usuário
	 */
	MSG001("MSG001"),

	/**
	 * MSG006 - Não é possivel excluir o registro, pois existem publicações vinculadas à tipos de documento!
	 */
	MSG006("MSG006"),

	/**
	 * MSG018 - Erro ao criar perfil no KeyCloak.
	 */
	MSG018("MSG018"),
	
	/**
	 * MSG019 - Erro ao listar perfis do usuário no KeyCloak
	 */
	MSG019("MSG019"),

	/**
	 * MSG020 - Erro ao listar permissões do perfil do usuario no KeyCloak
	 */
	MSG020("MSG020"),

	/**
	 * MSG021 – Erro ao vincular usuário ao perfil no KeyCloak.
	 */
	MSG021("MSG021"),

	/**
	 * MSG022 – Erro ao consultar perfil no KeyCloak
	 */
	MSG022("MSG022"),

	/**
	 * MSG023 – Perfil ja cadastrado
	 */
	MSG023("MSG023"),

	/**
	 * MSG024 – Perfil nao pode ser excluido
	 */
	MSG024("MSG024"),

	
	/**
	 * MSG024 – O nome do usuário tem que ter pelo menos um sobrenome.
	 */
	MSG025("MSG025"),

	/**
	 * MSG026=Perfil vinculado a uma conta. Não pode ser excluído.
	 */
	MSG026("MSG026"),

	/**
	 * MSG027=O nome do perfil {0} não pode ser alterado. 
	 */
	MSG027("MSG027"),

	/**
	 * MSG029 – Erro ao remover permissão ao perfil KeyCloak.
	 */
	MSG029("MSG029"),

	/**
	 * MSG030 – Erro na inclusão do UsuarioKeyCloak.
	 */
	MSG030("MSG030"),

	/**
	 * MSG031 – Erro na atualização do UsuarioKeyCloak.
	 */
	MSG031("MSG031"),

	/**
	 * MSG032 – Erro ao adicionar permissão ao perfil do UsuarioKeyCloak.
	 */
	MSG032("MSG032"),

	/**
	 * MSG034 – Erro ao adicionar múltiplas permissões ao perfil do UsuarioKeyCloak.
	 */
	MSG033("MSG033"),

	/**
	 * MSG034 – Erro ao alterar perfil KeyCloak
	 */
	MSG034("MSG034"),

	/**
	 * MSG035 – Usuário já cadastrado na base ou com dados divergentes. Favor revisar os dados
	 */
	MSG035("MSG035"),

	/**
	 * MSG036 – Erro de integração com o cadastro de usuário! Tentar novamente mais tarde!
	 */
	MSG036("MSG036"),

	/**
	 * MSG037 – Não foi possível remover esse usuário. Remover direto no Keycloak.
	 */
	MSG037("MSG037"),

	/**
	 * MSG038 – Não foi possível fazer o reset da senha. Realizar a troca de senha direto no Keycloak.
	 */
	MSG038("MSG038"),

	/**
	 * MSG039 – Um ou mais arquivos estao invalidos, favor verificar e realizar uma nova tentativa.
	 */
	MSG039("MSG039"),

    /**
     * MSG040 – Já existe um aviso com esse título. Informe um título diferente
     */
    MSG040("MSG040"),

	/**
	 * MSG041 – Não foi possivel excluir esse registro.
	 */
	MSG041("MSG041"),

	/**
	 * MSG042 – Ocorreu um erro ao salvar os arquivos do bloco, verificar se os arquivos foram submetidos ao precesso de upload.
	 */
	MSG042("MSG042"),

    /**
     * MSG043 – Já existe uma pergunta com esse título. Informe um título diferente.
     */
    MSG043("MSG043"),

	/**
	 * MSG043 – Já existe um registro com esse título. Informe um título diferente.
	 */
	MSG044("MSG044"),

	/**
	 * MSG043 – Já existe uma avaliacao com este nome. Informe um nome diferente.
	 */
	MSG045("MSG045"),

	/**
	 * MSG043 – A turma selecionada possui inscrições e não é possível realizar a exclusão.
	 */
	MSG046("MSG046"),

	/**
	 * MSG047 – Data Inicio deve ser menor ou igual a Data Fim para cadastro de Turmas.
	 */
	MSG047("MSG047"),

	/**
	 * MSG050 – CPF ja cadastrado na nossa base
	 */
	MSG050("MSG050"),

	/**
	 * MSG051 – Senha inválida
	 */
	MSG051("MSG051"),
	
	/**
	 * MSG052 – Senha obrigatória
	 */
	MSG052("MSG052"),
	
	/**
	 * MSG053 – Email já cadastrado
	 */
	MSG053("MSG053"),
	
	/**
	 * MSG054 – CPF obrigatório
	 */
	MSG054("MSG054"),
	
	/**
	 * MSG055 – CPF do usuario ja cadastradro no KeyCloak
	 */
	MSG055("MSG055"),
    
		/**
	 * MSG056 – Usuario não cadastradro no KeyCloak
	 */
	MSG056("MSG056"),
	
	/**
	 * MSG057 – ID perfil obrigatorio
	 */
	MSG057("MSG057"),
	
	/**
	 * MSG058 – Status do perfil não permite essa operação.
	 */
	MSG058("MSG058"),

	/**
	 * MSG059 – Perfil já cadastrado nesse conta.
	 */
	MSG059("MSG059"),
	
	/**
	 * MSG060 – Sigla do parâmetro informado é inválido ou inexistente.
	 */
	MSG060("MSG060"),

	/**
	 * MSG060 – O usuario da sessão não possui conta cadastrada.
	 */
	MSG061("MSG061"),

	/**
	 * MSG060 – Numero de tentativas para essa avaliação foi excedido.
	 */
	MSG062("MSG062"),

	/**
	 * MSG060 – Aluno já se encontra aprovado nesta avaliação;
	 */
	MSG063("MSG063"),

	/**
	 * MSG064 – Antes de publicar o curso, cadastre e publique ao menos um módulo.
	 */
	MSG064("MSG064"),

	/**
	 * MSG065 –  Para publicar o módulo, publique ao menos uma avaliação.
	 */
	MSG065("MSG065"),

	/**
	 * MSG070 – Para emissão do certificado o curso deve estar concluido.
	 */
	MSG070("MSG070"),

	/**
     * MSG201 - J\u00E1 existe uma tipologia com esse título. Informe um título diferente.
     */
    MSG201("MSG201"),
    /**
     * MSG202 - J\u00E1 existe uma trilha com esse título. Informe um título diferente.
     */
    MSG202("MSG202"),
    /**
     * MSG203 - N\u00E3o foi poss\u00EDvel excluir essa tipologia: h\u00E1 cursos vinculados.
     */
    MSG203("MSG203"),
    /**
     * MSG204 - N\u00E3o foi poss\u00EDvel excluir essa tipologia: h\u00E1 trilhas de aprendizagem vinculadas.
     */
    MSG204("MSG204"),
    /**
     * MSG205 - N\u00E3o \u00E9 poss\u00EDvel a inscri\u00E7\u00E3o pois j\u00E1 existe uma matr\u00EDcula nesse curso.
     */
    MSG205("MSG205"),
    /**
     * MSG206 - N\u00E3o h\u00E1 vagas dispon\u00EDveis para esse curso.
     */
    MSG206("MSG206"),
	/**
	 * MSG207 - Inscri\u00E7\u00E3o com situação incompat\u00EDvel para aprova\u00E7\u00E3
	 */
	MSG207("MSG207"),
	/**
	 * MSG208 - Inscri\u00E7\u00E3o com situação incompat\u00EDvel para aprova\u00E7\u00E3
	 */
	MSG208("MSG208"),
	/**
	 * MSG209 - Inscri\u00E7\u00E3o com situa\u00E7\u00E3o incompat\u00EDvel para cancelamento
	 */
	MSG209("MSG209"),
	/**
	 * MSG210 - Cancelamento permitido ap\u00F3s 5 dias da data de inscri\u00E7\u00E3o
	 */
	MSG210("MSG210"),
	/**
	 * MSG211 - Não é possível excluir este curso pois existem alunos matriculados.
	 */
	MSG211("MSG211"),
	/**
	 * MSG212 - Não é possível remover módulos ou avaliações de um curso com matrículas ativas.
	 */
	MSG212("MSG212"),
	/**
	 * MSG213 - Ao menos uma tipologia deve ser informada.
	 */
	MSG213("MSG213"),
	/**
	 * MSG214 - Usuário ou perfil inválidoS.
	 */
	MSG214("MSG214"),
	
	/**
	 * MSG215 - O curso já faz parte da sua lista de favoritos
	 */
	MSG215("MSG215"),
	/**
	 * MSG216 - Turma não está aberta
	 */
	MSG216("MSG216"),
	/**
	 * MSG216 - Não é possível despublicar esta tipologia pois ela está em uso por cursos ativos.
	 */
	MSG217("MSG217"),
	/**
	 * MSG220 - Já existe um vínculo ativo entre a conta e o perfil solicitado.
	 */
	MSG220("MSG220"),

	/**
	 * MSG221 - Existem turmas vinculadas a este curso que estão com status Aberta ou Em Breve
	 */
	MSG221("MSG221"),
	/**
	 * MSG222=N\u00e3o \u00e9 poss\u00edvel cancelar a inscri\u00E7\u00E3o, pois o aluno j\u00E1 concluiu o curso.
	 */
	MSG222("MSG222"),
	/**
	 * MSG223=N\u00e3o \u00e9 poss\u00edvel cancelar a inscri\u00E7\u00E3o pois o per\u00EDodo de cancelamento foi ultrapassado.
	 */
	MSG223("MSG223"),
	/**
	 * MSG224=Verificamos que sua matr\u00EDcula encontra-se em status de suspens\u00e3o por abandono, o que, neste momento, impede sua inscri\u00E7\u00E3o no curso desejado. Por favor, aguarde at\u00e9 a data {0} e tente novamente
	 */
	MSG224("MSG224"),
	/**
	 * MSG301 - Data de in\u00edcio da turma obrigat\u00f3ria para cursos presenciais ou h\u00edbridos.
	 */
	MSG301("MSG301"),
	/**
	 * ENTITY_NOTFOUND – Valor para {0} inválido ou inexistente.
	 */
	ENTITY_NOTFOUND("ENTITY_NOTFOUND"),

	/**
	 * Registro existente
	 */
	MSG_REG_CAD("MSG_REG_CAD"),

	/**
	 * ID_INVALIDO – Não é permitido o envio do identificador do registro na
	 * operação de inclusão.
	 */
	ID_INVALIDO("ID_INVALIDO"),

	/**
	 * ID_INVALIDO_URL -Identificador do registro no corpo da mensagem é diferente
	 * da url
	 */
	ID_INVALIDO_URL("ID_INVALIDO_URL"),

	ID_DOMINIO_INVALIDO("ID_DOMINIO_INVALIDO"),

	PARAM_INVALIDO("PARAM_INVALIDO");

	private String key;

	private MessageKeyEnum(String key) {
		this.key = key;
	}

	public final String getKey() {
		return key;
	}

}
