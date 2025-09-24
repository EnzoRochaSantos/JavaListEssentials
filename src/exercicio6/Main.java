package exercicio6;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Produto notebook = new Produto("Notebook Gamer", new Dinheiro(new BigDecimal("5000.00"), Moeda.BRL));
        Produto mouse = new Produto("Mouse Vertical", new Dinheiro(new BigDecimal("250.00"), Moeda.BRL));

        System.out.println("--- Fluxo de Compra Imutável ---");

        Carrinho carrinho1 = new Carrinho();
        System.out.println("1. Carrinho inicial (vazio): " + carrinho1);

        Carrinho carrinho2 = carrinho1.adicionarItem(notebook, 1);
        System.out.println("2. Carrinho após adicionar notebook: " + carrinho2);

        Carrinho carrinho3 = carrinho2.adicionarItem(mouse, 2);
        System.out.println("3. Carrinho após adicionar 2 mouses: " + carrinho3);

        try {
            Carrinho carrinhoFinal = carrinho3.aplicarCupomDesconto(new BigDecimal("0.15")); // 15%
            System.out.println("4. Carrinho final com 15% de desconto: " + carrinhoFinal);

            System.out.println("\n--- Verificando a Imutabilidade ---");
            System.out.println("O carrinho 3 permaneceu inalterado: " + carrinho3);

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}