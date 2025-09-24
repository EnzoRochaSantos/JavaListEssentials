package exercicio5;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        FormaPagamento cartaoValido = new CartaoCredito("1111222233334444");
        FormaPagamento cartaoInvalido = new CartaoCredito("1234");
        FormaPagamento boletoValido = new Boleto("123456789012345678901234567890123456789012345678");

        System.out.println("--- Testando Pagamento com Cartão Válido ---");
        try {
            cartaoValido.processarPagamento(new BigDecimal("150.75"));
        } catch (PagamentoInvalidoException e) {
            System.err.println("Erro: " + e.getMessage());
        }

        System.out.println("\n--- Testando Pagamento com Cartão Inválido ---");
        try {
            cartaoInvalido.processarPagamento(new BigDecimal("99.99"));
        } catch (PagamentoInvalidoException e) {
            System.err.println("Erro capturado: " + e.getMessage());
        }

        System.out.println("\n--- Testando Pagamento com Boleto Válido ---");
        try {
            boletoValido.processarPagamento(new BigDecimal("345.00"));
        } catch (PagamentoInvalidoException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
}