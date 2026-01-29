package br.gov.rj.pcapacitacao.model.enums;

import java.io.Serializable;
import java.util.Optional;
import java.util.stream.Stream;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import br.gov.rj.pcapacitacao.config.annotations.Dominio;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.DominioException;
import br.gov.rj.pcapacitacao.model.dto.dominio.DominioDto;

@JsonSerialize
@JsonDeserialize
@Dominio
public enum PaisEnum implements  BaseEnum, Serializable {
    AFEGANISTAO("004","Afeganistão"),
    AFRICA_DO_SUL("710","Africa do Sul"),
    ALBANIA("008","Albânia"),
    ALEMANHA("276","Alemanha"),
    ANDORRA("020","Andorra"),
    ANGOLA("024","Angola"),
    ANGUILLA("660","Anguilla"),
    ANTARTIDA("010","Antártida"),
    ANTIGUA_E_BARBUDA("028","Antígua e Barbuda"),
    ARABIA_SAUDITA("682","Arábia Saudita"),
    ARGELIA("012","Argélia"),
    ARGENTINA("032","Argentina"),
    ARMENIA("051","Armênia"),
    ARUBA("533","Aruba"),
    AUSTRALIA("036","Austrália"),
    AUSTRIA("040","Austria"),
    AZERBAIJAO("031","Azerbaijão"),
    BAHAMAS("044","Bahamas"),
    BAHREIN("048","Bahrein"),
    BANGLADESH("050","Bangladesh"),
    BARBADOS("052","Barbados"),
    BELARUS("112","Belarus"),
    BELGICA("056","Bélgica"),
    BELIZE("084","Belize"),
    BENIN("204","Benin"),
    BERMUDAS("060","Bermudas"),
    BOLIVIA("068","Bolívia"),
    BONAIRE_SANTO_EUSTAQUIO_E_SABA("535","Bonaire Santo Eustáquio e Saba"),
    BOSNIA_E_HERZEGOVINA("070","Bósnia e Herzegovina"),
    BOTSUANA("072","Botsuana"),
    BRASIL("076","Brasil"),
    BRUNEI_DARUSSALAM("096","Brunei Darussalam"),
    BULGARIA("100","Bulgária"),
    BURKINA_FASO("854","Burkina Faso"),
    BURUNDI("108","Burundi"),
    BUTAO("064","Butão"),
    CABO_VERDE("132","Cabo Verde"),
    CAMAROES("120","Camarões"),
    CAMBOJA("116","Camboja"),
    CANADA("124","Canadá"),
    CATAR("634","Catar"),
    CAZAQUISTAO("398","Cazaquistão"),
    CHADE("148","Chade"),
    CHILE("152","Chile"),
    CHINA("156","China"),
    CHIPRE("196","Chipre"),
    COLOMBIA("170","Colômbia"),
    COMORES("174","Comores"),
    CONGO_REPUBLICA_DEMOCRATICA("180","Congo (República Democrática do Congo)"),
    CONGO("178","Congo"),
    COREIA_DO_NORTE("408","Coreia do Norte"),
    COREIA_DO_SUL("410","Coreia do Sul"),
    COSTA_DO_MARFIM("384","Costa do Marfim"),
    COSTA_RICA("188","Costa Rica"),
    CROACIA("191","Croácia"),
    CUBA("192","Cuba"),
    CURACAO("531","Curaçao"),
    DINAMARCA("208","Dinamarca"),
    DJIBUTI("262","Djibuti"),
    DOMINICA("212","Dominica"),
    EGITO("818","Egito"),
    EL_SALVADOR("222","El Salvador"),
    EMIRADOS_ARABES_UNIDOS("784","Emirados Arabes Unidos"),
    EQUADOR("218","Equador"),
    ERITREIA("232","Eritreia"),
    ESLOVAQUIA("703","Eslováquia"),
    ESLOVENIA("705","Eslovênia"),
    ESPANHA("724","Espanha"),
    ESTADOS_UNIDOS("840","Estados Unidos"),
    ESTONIA("233","Estônia"),
    ESWATINI("748","Eswatini"),
    ETIOPIA("231","Etiópia"),
    FIJI("242","Fiji"),
    FILIPINAS("608","Filipinas"),
    FINLANDIA("246","Finlândia"),
    FRANCA("250","França"),
    GABAO("266","Gabão"),
    GAMBIA("270","Gâmbia"),
    GANA("288","Gana"),
    GEORGIA("268","Geórgia"),
    GIBRALTAR("292","Gibraltar"),
    GRANADA("308","Granada"),
    GRECIA("300","Grécia"),
    GROENLANDIA("304","Groenlândia"),
    GUADALUPE("312","Guadalupe"),
    GUAM("316","Guam"),
    GUATEMALA("320","Guatemala"),
    GUERNSEY("831","Guernsey"),
    GUIANA_FRANCESA("254","Guiana Francesa"),
    GUIANA("328","Guiana"),
    GUINE_EQUATORIAL("226","Guiné Equatorial"),
    GUINE_BISSAU("624","Guiné-Bissau"),
    GUINE("324","Guiné"),
    HAITI("332","Haiti"),
    HONDURAS("340","Honduras"),
    HONG_KONG("344","Hong Kong"),
    HUNGRIA("348","Hungria"),
    IEMEN("887","Iêmen"),
    ILHA_BOUVET("074","Ilha Bouvet"),
    ILHA_CHRISTMAS("162","Ilha Christmas"),
    ILHA_DE_MAN("833","Ilha de Man"),
    ILHA_NORFOLK("574","Ilha Norfolk"),
    ILHAS_ALAND("248","Ilhas Åland"),
    ILHAS_CAYMAN("136","Ilhas Cayman"),
    ILHAS_COCOS_KEELING("166","Ilhas Cocos (Keeling)"),
    ILHAS_COOK("184","Ilhas Cook"),
    ILHAS_FAROE("234","Ilhas Faroe"),
    ILHAS_GEORGIA_DO_SUL_E_SANDWICH_DO_SUL("239","Ilhas Geórgia do Sul e Sandwich do Sul"),
    ILHAS_HEARD_E_MCDONALD("334","Ilhas Heard e McDonald"),
    ILHAS_MALVINAS("238","Ilhas Malvinas (Falkland)"),
    ILHAS_MARIANAS_DO_NORTE("580","Ilhas Marianas do Norte"),
    ILHAS_MARSHALL("584","Ilhas Marshall"),
    ILHAS_MENORES("581","Ilhas Menores Distantes dos Estados Unidos"),
    ILHAS_SALOMAO("090","Ilhas Salomão"),
    ILHAS_TURKS_E_CAICOS("796","Ilhas Turks e Caicos"),
    ILHAS_VIRGENS_AMERICANAS("850","Ilhas Virgens Americanas"),
    ILHAS_VIRGENS_BRITANICAS("092","Ilhas Virgens Britânicas"),
    INDIA("356","India"),
    INDONESIA("360","Indonésia"),
    IRA("364","Irã"),
    IRAQUE("368","Iraque"),
    IRLANDA("372","Irlanda"),
    ISLANDIA("352","Islândia"),
    ISRAEL("376","Israel"),
    ITALIA("380","Itália"),
    JAMAICA("388","Jamaica"),
    JAPAO("392","Japão"),
    JERSEY("832","Jersey"),
    JORDANIA("400","Jordânia"),
    KIRIBATI("296","Kiribati"),
    KUWAIT("414","Kuwait"),
    LAOS("418","Laos"),
    LESOTO("426","Lesoto"),
    LETONIA("428","Letônia"),
    LIBANO("422","Líbano"),
    LIBERIA("430","Libéria"),
    LIBIA("434","Líbia"),
    LIECHTENSTEIN("438","Liechtenstein"),
    LITUANIA("440","Lituânia"),
    LUXEMBURGO("442","Luxemburgo"),
    MACAU("446","Macau"),
    MACEDONIA_DO_NORTE("807","Macedônia do Norte"),
    MADAGASCAR("450","Madagascar"),
    MALASIA("458","Malásia"),
    MALAWI("454","Malawi"),
    MALDIVAS("462","Maldivas"),
    MALI("466","Mali"),
    MALTA("470","Malta"),
    MARROCOS("504","Marrocos"),
    MARTINICA("474","Martinica"),
    MAURICIO("480","Maurício"),
    MAURITANIA("478","Mauritânia"),
    MAYOTTE("175","Mayotte"),
    MEXICO("484","México"),
    MICRONESIA("583","Micronésia"),
    MOCAMBIQUE("508","Moçambique"),
    MOLDAVIA("498","Moldávia"),
    MONACO("492","Mônaco"),
    MONGOLIA("496","Mongólia"),
    MONTENEGRO("499","Montenegro"),
    MONTSERRAT("500","Montserrat"),
    MYANMAR("104","Myanmar"),
    NAMIBIA("516","Namíbia"),
    NAURU("520","Nauru"),
    NEPAL("524","Nepal"),
    NICARAGUA("558","Nicarágua"),
    NIGER("562","Níger"),
    NIGERIA("566","Nigéria"),
    NIUE("570","Niue"),
    NORUEGA("578","Noruega"),
    NOVA_CALEDONIA("540","Nova Caledônia"),
    NOVA_ZELANDIA("554","Nova Zelândia"),
    OMA("512","Omã"),
    PAISES_BAIXOS("528","Países Baixos"),
    PALAU("585","Palau"),
    PALESTINA("275","Palestina"),
    PANAMA("591","Panamá"),
    PAPUA_NOVA_GUINE("598","Papua-Nova Guiné"),
    PAQUISTAO("586","Paquistão"),
    PARAGUAI("600","Paraguai"),
    PERU("604","Peru"),
    PITCAIRN("612","Pitcairn"),
    POLINESIA_FRANCESA("258","Polinésia Francesa"),
    POLONIA("616","Polônia"),
    PORTO_RICO("630","Porto Rico"),
    PORTUGAL("620","Portugal"),
    QUENIA("404","Quênia"),
    QUIRGUISTAO("417","Quirguistão"),
    REINO_UNIDO("826","Reino Unido"),
    REPUBLICA_CENTRO_AFRICANA("140","República Centro-Africana"),
    REPUBLICA_DOMINICANA("214","República Dominicana"),
    REUNIAO("638","Reunião"),
    ROMENIA("642","Romênia"),
    RUANDA("646","Ruanda"),
    RUSSIA("643","Rússia"),
    SAARA_OCIDENTAL("732","Saara Ocidental"),
    SAMOA_AMERICANA("016","Samoa Americana"),
    SAMOA("882","Samoa"),
    SAN_MARINO("674","San Marino"),
    SANTA_HELENA("654","Santa Helena"),
    SANTA_LUCIA("662","Santa Lúcia"),
    SANTA_SE_VATICANO("336","Santa Sé (Vaticano)"),
    SAO_BARTOLOMEU("652","São Bartolomeu"),
    SAO_CRISTOVAO_E_NEVIS("659","São Cristóvão e Névis"),
    SAO_MARTINHO_FRANCA("663","São Martinho (França)"),
    SAO_MARTINHO_PAISES_BAIXOS("534","São Martinho (Países Baixos)"),
    SAO_PEDRO_E_MIQUELAO("666","São Pedro e Miquelão"),
    SAO_TOME_E_PRINCIPE("678","São Tomé e Príncipe"),
    SAO_VICENTE_E_GRANADINAS("670","São Vicente e Granadinas"),
    SENEGAL("686","Senegal"),
    SERRA_LEOA("694","Serra Leoa"),
    SERVIA("688","Sérvia"),
    SEYCHELLES("690","Seychelles"),
    SINGAPURA("702","Singapura"),
    SIRIA("760","Síria"),
    SOMALIA("706","Somália"),
    SRI_LANKA("144","Sri Lanka"),
    SUDAO_DO_SUL("728","Sudão do Sul"),
    SUDAO("729","Sudão"),
    SUECIA("752","Suécia"),
    SUICA("756","Suíça"),
    SURINAME("740","Suriname"),
    SVALBARD_E_JAN_MAYEN("744","Svalbard e Jan Mayen"),
    TAILANDIA("764","Tailândia"),
    TAIWAN("158","Taiwan"),
    TAJIQUISTAO("762","Tajiquistão"),
    TANZANIA("834","Tanzânia"),
    TCHEQUIA("203","Tchéquia"),
    TERRITORIO_BRITANICO_DO_OCEANO_INDICO("086","Território Britânico do Oceano Indico"),
    TERRITORIOS_FRANCESES_DO_SUL("260","Territórios Franceses do Sul"),
    TIMOR_LESTE("626","Timor-Leste"),
    TOGO("768","Togo"),
    TOKELAU("772","Tokelau"),
    TONGA("776","Tonga"),
    TRINIDAD_E_TOBAGO("780","Trinidad e Tobago"),
    TUNISIA("788","Tunísia"),
    TURCOMENISTAO("795","Turcomenistão"),
    TURQUIA("792","Turquia"),
    TUVALU("798","Tuvalu"),
    UCRANIA("804","Ucrânia"),
    UGANDA("800","Uganda"),
    URUGUAI("858","Uruguai"),
    UZBEQUISTAO("860","Uzbequistão"),
    VANUATU("548","Vanuatu"),
    VENEZUELA("862","Venezuela"),
    VIETNA("704","Vietnã"),
    WALLIS_E_FUTUNA("876","Wallis e Futuna"),
    ZAMBIA("894","Zâmbia"),
    ZIMBABUE("716","Zimbábue");

    private String codigo;
    private String descricao;

    @JsonCreator
    public static PaisEnum forValue(final String value) {
        if (value == null) {
            return null;
        }
        try {
            Optional<PaisEnum> enumValue = findByCodigo(value.toUpperCase());
            if (enumValue.isPresent()) {
                return enumValue.get();
            }
        } catch (Exception e) {
            throw new DominioException(MessageKeyEnum.ID_DOMINIO_INVALIDO);
        }
        return null;
    }

    public static Optional<PaisEnum> findByCodigo(final String codigo) {
        return stream().filter(e -> e.getCodigo().equalsIgnoreCase(codigo)).findFirst();
    }

    public static Stream<PaisEnum> stream() {
        return Stream.of(PaisEnum.values());
    }

    private PaisEnum(String codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    @JsonValue
    public DominioDto getDominio() {
        return new DominioDto(this.name(), this.getCodigo(), this.getDescricao());
    }
}
