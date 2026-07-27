package br.com.nat.fundamentos.relacionamentos;

public class Aluno {
    private String nome;
    private Curso curso;

    public Aluno(String nome, Curso curso){
        this.nome = nome;
        this.curso = curso;
    }

    public String getNome() {
        return nome;
    }

    public String getCurso() {
        return curso.getCurso();
    }

}
