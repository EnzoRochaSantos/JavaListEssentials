package exercicio4;

public class Bicicleta implements IMeioTransporte {
    private int velocidade = 0;
    private static final int VELOCIDADE_MAXIMA = 30;

    @Override
    public void acelerar() {
        if (velocidade >= VELOCIDADE_MAXIMA) {
            System.out.println("Bicicleta já está na velocidade máxima!");
            return;
        }
        velocidade += 10;
        System.out.println("Bicicleta acelerando. Velocidade atual: " + velocidade + " km/h");
    }

    @Override
    public void frear() {
        if (velocidade <= 0) {
            System.out.println("Bicicleta já está parada.");
            return;
        }
        velocidade -= 10;
        System.out.println("Bicicleta freando. Velocidade atual: " + velocidade + " km/h");
    }
}