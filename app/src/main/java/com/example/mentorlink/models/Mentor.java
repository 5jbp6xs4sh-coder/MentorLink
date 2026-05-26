package com.example.mentorlink.models;

public class Mentor {
    private int id;
    private String nome;
    private String curso;
    private String periodo;
    private String especialidade;
    private float avaliacao;
    private int totalMentorias;
    private String foto;

    public Mentor() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public float getAvaliacao() { return avaliacao; }
    public void setAvaliacao(float avaliacao) { this.avaliacao = avaliacao; }
    public int getTotalMentorias() { return totalMentorias; }
    public void setTotalMentorias(int totalMentorias) { this.totalMentorias = totalMentorias; }
    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }
}
