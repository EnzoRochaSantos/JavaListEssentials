package exercicio4;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        IMeioTransporte meuCarro = new Carro();
        IMeioTransporte minhaBicicleta = new Bicicleta();

        List<IMeioTransporte> veiculos = new ArrayList<>();
        veiculos.add(meuCarro);
        veiculos.add(minhaBicicleta);

        System.out.println("--- Demonstrando Polimorfismo com Interface ---");

        for (IMeioTransporte veiculo : veiculos) {
            System.out.println("\nTestando o veículo: " + veiculo.getClass().getSimpleName());
            veiculo.acelerar();
            veiculo.acelerar();
            veiculo.frear();
        }
    }
}