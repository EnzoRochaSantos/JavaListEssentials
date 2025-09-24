package exercicio1;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Demonstração de Uso Válido ---");
        try {
            Produto produto1 = new Produto("Laptop", 3500.00, 10);
            System.out.println("Produto criado com sucesso: " + produto1);

            produto1.setPreco(3200.50);
            produto1.setQuantidadeEmEstoque(8);
            System.out.println("Produto alterado com sucesso: " + produto1);

        } catch (IllegalArgumentException e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        System.out.println("\n--- Tentativas de Atribuições Inválidas ---");

        try {
            new Produto("Mouse", -10.00, 50);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar produto (preço inválido): " + e.getMessage());
        }

        try {
            new Produto(" ", 150.00, 30);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar produto (nome inválido): " + e.getMessage());
        }

        try {
            Produto produto2 = new Produto("Teclado", 150.00, 20);
            System.out.println("Produto criado: " + produto2);
            produto2.setQuantidadeEmEstoque(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao alterar produto (quantidade inválida): " + e.getMessage());
        }
    }
}