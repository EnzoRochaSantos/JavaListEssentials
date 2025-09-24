package exercicio2;

public class Main {
    public static void main(String[] args) {
        // Criando um produto para os testes
        Produto tv = new Produto("Smart TV 50\"", 2500.00, 15);

        System.out.println("--- Teste de Desconto Válido ---");
        System.out.println("Preço original: " + tv);
        try {
            tv.aplicarDesconto(10); // Desconto de 10%
            System.out.println("Preço com 10% de desconto: " + tv);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("\n--- Teste de Desconto Inválido (negativo) ---");
        System.out.println("Preço atual: " + tv);
        try {
            tv.aplicarDesconto(-5); // Tentativa de desconto negativo
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
        System.out.println("Preço permaneceu o mesmo: " + tv);


        System.out.println("\n--- Teste de Desconto Inválido (acima do limite) ---");
        System.out.println("Preço atual: " + tv);
        try {
            tv.aplicarDesconto(60); // Tentativa de desconto de 60%
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
        System.out.println("Preço permaneceu o mesmo: " + tv);
    }
}