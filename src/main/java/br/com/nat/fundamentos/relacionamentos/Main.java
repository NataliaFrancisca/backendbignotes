package br.com.nat.fundamentos.relacionamentos;

public class Main {

    public static void main(String[] args) {
        // ASSOCIAÇÃO -> UMA CLASSE CONHECE A OUTRA
        // o aluno possui associação com o curso
        Curso curso = new Curso("ADS");
        Aluno aluno = new Aluno("Don L", curso);
        System.out.println("Aluno: " + aluno.getNome() + ", está no curso: " + aluno.getCurso());

        // AGREGAÇÃO -> OS OBJETOS PODEM EXISTIR SOZINHOS
        Professor professor1 = new Professor("Mc Luanna");
        Professor professor2 = new Professor("Tracie");

        Departamento departamento = new Departamento();
        departamento.adicionar(professor1);
        departamento.adicionar(professor2);
        // professor dentro de um departamento
        System.out.println("Professores: " + departamento.professores);
        // professor sozinho
        System.out.println("Professor A: " + professor1.getNome());

        // COMPOSIÇÃO -> O OBJETO FILHO NÃO EXISTE SEM O PAI
        // o pedido sozinho não tem sentido, precisa estar associado a classe de pedidos
        ItemPedido itemPedido1 = new ItemPedido(23, "Joana");
        ItemPedido itemPedido2 = new ItemPedido(24, "Luana");
        Pedido pedidos = new Pedido();
        pedidos.add(itemPedido1);
        pedidos.add(itemPedido2);
        System.out.println("Pedidos: " + pedidos.getItens());

    }
}
