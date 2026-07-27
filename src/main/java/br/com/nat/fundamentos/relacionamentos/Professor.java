package br.com.nat.fundamentos.relacionamentos;

public class Professor {
    private String nome;

    public Professor(String nome){
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
