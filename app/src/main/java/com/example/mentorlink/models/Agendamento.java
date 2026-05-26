package com.example.mentorlink.models;

public class Agendamento {
    private int id;
    private String mentor;
    private String mentorado;
    private String data;
    private String horario;
    private String tema;
    private String modalidade;
    private String observacoes;
    private String status;

    public Agendamento() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMentor() { return mentor; }
    public void setMentor(String mentor) { this.mentor = mentor; }
    public String getMentorado() { return mentorado; }
    public void setMentorado(String mentorado) { this.mentorado = mentorado; }
    public String getData() { return data; }
    public void setData(String data) { this.data = data; }
    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }
    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }
    public String getModalidade() { return modalidade; }
    public void setModalidade(String modalidade) { this.modalidade = modalidade; }
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
