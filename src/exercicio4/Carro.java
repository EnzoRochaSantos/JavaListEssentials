package exercicio4;

public class Carro implements IMeioTransporte {
    private int velocidade = 0;
    private static final int VELOCIDADE_MAXIMA = 180;

    @Override
    public void acelerar() {
        if (velocidade >= VELOCIDADE_MAXIMA) {
            System.out.println("Carro já está na velocidade máxima!");
            return;
        }
        velocidade += 10;
        System.out.println("Carro acelerando. Velocidade atual: " + velocidade + " km/h");
    }

    @Override
    public void frear() {
        if (velocidade <= 0) {
            System.out.println("Carro já está parado.");
            return;
        }
        velocidade -= 10;
        System.out.println("Carro freando. Velocidade atual: " + velocidade + " km/h");
    }
}