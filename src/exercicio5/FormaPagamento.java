package exercicio5;

import java.math.BigDecimal;

/**
 * Classe abstrata que define o "molde" para todas as formas de pagamento.
 * Ela contém lógica comum (processarPagamento) e força as filhas
 * a implementarem a lógica específica (validarPagamento).
 */
public abstract class FormaPagamento {
    protected BigDecimal valor;
    protected boolean pagamentoEfetuado = false;


    public abstract void validarPagamento() throws PagamentoInvalidoException;


    public void processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        System.out.println("Iniciando processamento de pagamento de R$" + valor + " via " + this.getClass().getSimpleName());
        this.valor = valor;


        validarPagamento();

        this.pagamentoEfetuado = true;
        System.out.println("Pagamento validado e efetuado com sucesso!");
    }
}