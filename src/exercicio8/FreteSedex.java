package exercicio8;

import java.math.BigDecimal;

public class FreteSedex implements CalculadoraFrete {
    @Override
    public BigDecimal calcular(Pedido pedido) {
        // Exemplo: 10% do valor do pedido, com um mínimo de R$15.00
        BigDecimal frete = pedido.getValorTotal().multiply(new BigDecimal("0.10"));
        if (frete.compareTo(new BigDecimal("15.00")) < 0) {
            return new BigDecimal("15.00");
        }
        return frete;
    }
}