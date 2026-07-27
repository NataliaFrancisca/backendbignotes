package br.com.nat.fundamentos.poo;

public class Aluno {
    private String name;
    private int age;
    private double grade;

    public Aluno(String name, int age, double grade){
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public int getAge() {
        return age;
    }

    public double getGrade() {
        return grade;
    }

    public String getName() {
        return name;
    }
}
