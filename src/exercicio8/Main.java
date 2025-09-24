package exercicio8;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido(new BigDecimal("120.00"), new FreteSedex());

        System.out.println("--- Calculadora de Frete Flexível ---");

        System.out.printf("Valor do frete via SEDEX: R$%.2f\n", pedido.calcularFrete());

        pedido.setEstrategiaFrete(new FretePac());
        System.out.printf("Valor do frete via PAC: R$%.2f\n", pedido.calcularFrete());

        pedido.setEstrategiaFrete(new RetiradaNaLoja());
        System.out.printf("Valor do frete para Retirada na Loja: R$%.2f\n", pedido.calcularFrete());

        System.out.println("\n--- Usando uma Estratégia Promocional com Lambda ---");

        CalculadoraFrete freteGratisPromocional = (p) -> {
            if (p.getValorTotal().compareTo(new BigDecimal("100.00")) > 0) {
                System.out.println("Promoção de frete grátis aplicada!");
                return BigDecimal.ZERO;
            }
            // Se não ganhar frete grátis, usa o PAC como padrão.
            return new FretePac().calcular(p);
        };

        pedido.setEstrategiaFrete(freteGratisPromocional);
        System.out.printf("Valor do frete com a promoção: R$%.2f\n", pedido.calcularFrete());

        Pedido pedidoPequeno = new Pedido(new BigDecimal("80.00"), freteGratisPromocional);
        System.out.printf("Valor do frete para pedido pequeno com a mesma promoção: R$%.2f\n", pedidoPequeno.calcularFrete());
    }
}