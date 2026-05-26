package com.example.mentorlink.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private static final String PREF_NAME = "MentorLinkSession";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USER_ID = "userId";
    private static final String KEY_USER_NOME = "userNome";
    private static final String KEY_USER_EMAIL = "userEmail";
    private static final String KEY_USER_TIPO = "userTipo";
    private static final String KEY_USER_CURSO = "userCurso";
    private static final String KEY_USER_PERIODO = "userPeriodo";
    private static final String KEY_USER_ESPECIALIDADE = "userEspecialidade";
    private static final String KEY_DARK_MODE = "darkMode";

    private final SharedPreferences prefs;
    private final SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    public void criarSessao(int id, String nome, String email, String tipo, String curso, String periodo, String especialidade) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putInt(KEY_USER_ID, id);
        editor.putString(KEY_USER_NOME, nome);
        editor.putString(KEY_USER_EMAIL, email);
        editor.putString(KEY_USER_TIPO, tipo);
        editor.putString(KEY_USER_CURSO, curso);
        editor.putString(KEY_USER_PERIODO, periodo);
        editor.putString(KEY_USER_ESPECIALIDADE, especialidade);
        editor.apply();
    }

    public void encerrarSessao() {
        editor.clear();
        editor.apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public int getUserId() { return prefs.getInt(KEY_USER_ID, -1); }
    public String getUserNome() { return prefs.getString(KEY_USER_NOME, ""); }
    public String getUserEmail() { return prefs.getString(KEY_USER_EMAIL, ""); }
    public String getUserTipo() { return prefs.getString(KEY_USER_TIPO, ""); }
    public String getUserCurso() { return prefs.getString(KEY_USER_CURSO, ""); }
    public String getUserPeriodo() { return prefs.getString(KEY_USER_PERIODO, ""); }
    public String getUserEspecialidade() { return prefs.getString(KEY_USER_ESPECIALIDADE, ""); }

    public void setDarkMode(boolean enabled) {
        editor.putBoolean(KEY_DARK_MODE, enabled);
        editor.apply();
    }

    public boolean isDarkMode() {
        return prefs.getBoolean(KEY_DARK_MODE, false);
    }
}
