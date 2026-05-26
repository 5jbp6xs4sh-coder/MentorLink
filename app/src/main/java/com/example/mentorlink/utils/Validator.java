package com.example.mentorlink.utils;

import android.util.Patterns;

public class Validator {

    private Validator() {}

    public static boolean isEmailValido(String email) {
        return email != null && !email.isEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    public static boolean isCampoVazio(String campo) {
        return campo == null || campo.trim().isEmpty();
    }

    public static boolean isSenhaValida(String senha) {
        return senha != null && senha.length() >= 6;
    }

    public static boolean senhasIguais(String senha, String confirmacao) {
        return senha != null && senha.equals(confirmacao);
    }

    public static String primeiroNome(String nomeCompleto) {
        if (nomeCompleto == null || nomeCompleto.isEmpty()) return "";
        String[] partes = nomeCompleto.trim().split(" ");
        return partes[0];
    }
}
