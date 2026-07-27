package br.com.nat.fundamentos.poo;

public abstract class Pessoa {
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    public void apresentar(){
        System.out.println("Olá, meu nome é: " + nome);
    }

    public abstract void trabalhar();
}
