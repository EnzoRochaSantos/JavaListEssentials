package exercicio3;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Funcionario {
    protected String nome;
    protected BigDecimal salario;

    public Funcionario(String nome, BigDecimal salario) {
        this.nome = nome;
        if (salario == null || salario.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O salário não pode ser nulo ou negativo.");
        }
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getSalario() {
        return salario;
    }


    public BigDecimal calcularBonus() {
        return BigDecimal.ZERO;
    }
}