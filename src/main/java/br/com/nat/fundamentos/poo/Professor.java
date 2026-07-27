package br.com.nat.fundamentos.poo;

public class Professor extends Pessoa {
    public Professor(String nome, int idade){
        super(nome, idade);
    }

    @Override
    public void trabalhar() {
        System.out.println("dar aulas");
    }
}
