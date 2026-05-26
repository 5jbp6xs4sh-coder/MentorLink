package com.example.mentorlink.models;

public class Usuario {
    private int id;
    private String nome;
    private String email;
    private String senha;
    private String curso;
    private String periodo;
    private String tipo;
    private String especialidade;
    private String foto;

    public Usuario() {}

    public Usuario(String nome, String email, String senha, String curso, String periodo, String tipo, String especialidade) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.curso = curso;
        this.periodo = periodo;
        this.tipo = tipo;
        this.especialidade = especialidade;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }
}
