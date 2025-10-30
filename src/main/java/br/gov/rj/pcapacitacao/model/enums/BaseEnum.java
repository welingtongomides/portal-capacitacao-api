package br.gov.rj.pcapacitacao.model.enums;

public interface BaseEnum {

    default Object getId() {
        return ((Enum<?>) this).name();
    }

    default String getNome() {
        return ((Enum<?>) this).name();
    }

    default Boolean filtrar() {
        return true;
    }
}
