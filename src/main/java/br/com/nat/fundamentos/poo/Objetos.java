package br.com.nat.fundamentos.poo;

public class Objetos {
    public static void main(String[] args) {
        // objetos = objetos são instâncias de uma classe
        // no caso a classe é a Aluno
        Aluno a = new Aluno("Natalia", 15, 8.4);
        Aluno b = new Aluno("Luiz", 16, 9.0);

        System.out.println(a.getName());
        System.out.println(b.getName());

        Professor pa = new Professor("Tasha", 34);
        Coordenador ca = new Coordenador("Duquesa", 56);

        pa.apresentar();
        ca.apresentar();
    }
}
