package br.gov.rj.pcapacitacao.config.annotations;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Dominio {

    String descricao() default "descricao";

    String codigo() default "codigo";


    boolean usar_enumstring() default false;

}