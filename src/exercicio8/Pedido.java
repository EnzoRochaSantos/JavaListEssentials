package exercicio8;

import java.math.BigDecimal;

public class Pedido {
    private final BigDecimal valorTotal;
    private CalculadoraFrete estrategiaFrete;

    public Pedido(BigDecimal valorTotal, CalculadoraFrete estrategiaInicial) {
        this.valorTotal = valorTotal;
        this.estrategiaFrete = estrategiaInicial;
    }

    public void setEstrategiaFrete(CalculadoraFrete estrategiaFrete) {
        this.estrategiaFrete = estrategiaFrete;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public BigDecimal calcularFrete() {
        return this.estrategiaFrete.calcular(this);
    }
}