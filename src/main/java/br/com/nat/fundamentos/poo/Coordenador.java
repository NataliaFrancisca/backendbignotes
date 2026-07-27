package br.com.nat.fundamentos.poo;

public class Coordenador extends Pessoa {

    public Coordenador(String nome, int idade){
        super(nome, idade);
    }

    @Override
    public void trabalhar(){
        System.out.println("Estudar.");
    }
}
