package br.com.nat.fundamentos.relacionamentos;

import java.util.ArrayList;
import java.util.List;

public class Departamento {
    List<Professor> professores;

    public Departamento(){
        this.professores = new ArrayList<>();
    }

    public void adicionar(Professor professor){
        this.professores.add(professor);
    }
}
