package exercicio3;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Funcionario gerente = new Gerente("Katherine Jones", new BigDecimal("10000.00"));
        Funcionario dev = new Desenvolvedor("Catherine Seras", new BigDecimal("6000.00"));

        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(gerente);
        funcionarios.add(dev);

        System.out.println("--- Calculando Bônus dos Funcionários ---");

        for (Funcionario f : funcionarios) {
            BigDecimal bonus = f.calcularBonus();
            System.out.printf("Funcionário: %s, Cargo: %s, Bônus: R$%.2f\n",
                    f.getNome(), f.getClass().getSimpleName(), bonus);
        }
    }
}