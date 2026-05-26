package com.example.mentorlink.models;

public class Progresso {
    private int id;
    private int usuarioId;
    private int totalSessoes;
    private int metasConcluidas;
    private String observacoes;

    public Progresso() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }
    public int getTotalSessoes() { return totalSessoes; }
    public void setTotalSessoes(int totalSessoes) { this.totalSessoes = totalSessoes; }
    public int getMetasConcluidas() { return metasConcluidas; }
    public void setMetasConcluidas(int metasConcluidas) { this.metasConcluidas = metasConcluidas; }
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
}
