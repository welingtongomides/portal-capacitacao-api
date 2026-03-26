package br.gov.rj.pcapacitacao.service.utils;

public class StringUtil {
    public static String mascararCpf(String cpf) {
        if (cpf == null) {
            return null;
        }
        return cpf.substring(0, 3) + ".***.***-**";
    }
}
