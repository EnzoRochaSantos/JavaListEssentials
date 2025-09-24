package exercicio8;

import java.math.BigDecimal;

public class FretePac implements CalculadoraFrete {
    @Override
    public BigDecimal calcular(Pedido pedido) {
        // Exemplo: 5% do valor do pedido, com um mínimo de R$8.00
        BigDecimal frete = pedido.getValorTotal().multiply(new BigDecimal("0.05"));
        if (frete.compareTo(new BigDecimal("8.00")) < 0) {
            return new BigDecimal("8.00");
        }
        return frete;
    }
}