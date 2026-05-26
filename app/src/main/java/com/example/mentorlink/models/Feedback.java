package com.example.mentorlink.models;

public class Feedback {
    private int id;
    private int agendamentoId;
    private float nota;
    private String comentario;
    private String mentorNome;
    private String data;

    public Feedback() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getAgendamentoId() { return agendamentoId; }
    public void setAgendamentoId(int agendamentoId) { this.agendamentoId = agendamentoId; }
    public float getNota() { return nota; }
    public void setNota(float nota) { this.nota = nota; }
    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
    public String getMentorNome() { return mentorNome; }
    public void setMentorNome(String mentorNome) { this.mentorNome = mentorNome; }
    public String getData() { return data; }
    public void setData(String data) { this.data = data; }
}
