package exercicio5;

public class Boleto extends FormaPagamento {
    private String codigoDeBarras;

    public Boleto(String codigoDeBarras) {
        this.codigoDeBarras = codigoDeBarras;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        System.out.println("Validando código de barras do boleto...");
        if (codigoDeBarras == null || !codigoDeBarras.matches("\\d{48}")) { // Exemplo: verifica se tem 48 dígitos numéricos
            throw new PagamentoInvalidoException("Código de barras do boleto é inválido.");
        }
        System.out.println("Boleto é válido.");
    }
}