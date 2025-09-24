package exercicio7;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        IRepository<Produto, Integer> repoProdutos = new InMemoryRepository<>();
        // A linha abaixo estava faltando
        IRepository<Cliente, Integer> repoClientes = new InMemoryRepository<>();

        System.out.println("--- Gerenciando Produtos ---");
        repoProdutos.salvar(new Produto(1, "Teclado Mecânico"));
        repoProdutos.salvar(new Produto(2, "Monitor Ultrawide"));

        System.out.println("Todos os produtos: " + repoProdutos.listarTodos());

        Optional<Produto> produtoBuscado = repoProdutos.buscarPorId(1);
        produtoBuscado.ifPresent(p -> System.out.println("Produto encontrado: " + p));

        try {
            repoProdutos.remover(2);
            System.out.println("Produtos após remoção: " + repoProdutos.listarTodos());
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n--- Gerenciando Clientes ---");
        // Agora estas linhas funcionarão, pois repoClientes existe
        repoClientes.salvar(new Cliente(101, "Carlos"));
        repoClientes.salvar(new Cliente(102, "Beatriz"));

        System.out.println("Todos os clientes: " + repoClientes.listarTodos());

        try {
            repoClientes.remover(999);
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("Erro capturado ao tentar remover cliente inexistente: " + e.getMessage());
        }
    }
}