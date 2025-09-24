package exercicio6;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Carrinho {
    private final List<ItemCarrinho> itens;

    public Carrinho() {
        this.itens = Collections.emptyList();
    }

    private Carrinho(List<ItemCarrinho> itens) {
        this.itens = Collections.unmodifiableList(new ArrayList<>(itens));
    }

    public List<ItemCarrinho> getItens() {
        return itens;
    }

    public Carrinho adicionarItem(Produto produto, int quantidade) {
        List<ItemCarrinho> novosItens = new ArrayList<>(this.itens);
        novosItens.add(new ItemCarrinho(produto, quantidade));
        return new Carrinho(novosItens);
    }

    public Carrinho aplicarCupomDesconto(BigDecimal porcentagem) {
        if (porcentagem.compareTo(BigDecimal.ZERO) < 0 || porcentagem.compareTo(new BigDecimal("0.3")) > 0) {
            throw new IllegalArgumentException("Cupom de desconto deve ser entre 0% e 30%.");
        }

        BigDecimal fatorDesconto = BigDecimal.ONE.subtract(porcentagem);

        List<ItemCarrinho> itensComDesconto = this.itens.stream()
                .map(item -> {
                    BigDecimal precoOriginal = item.getProduto().getPreco().getValor();
                    BigDecimal novoPrecoValor = precoOriginal.multiply(fatorDesconto)
                            .setScale(2, RoundingMode.HALF_EVEN);

                    Dinheiro novoPreco = new Dinheiro(novoPrecoValor, item.getProduto().getPreco().getMoeda());
                    return item.comPrecoAtualizado(novoPreco);
                })
                .collect(Collectors.toList());

        return new Carrinho(itensComDesconto);
    }

    @Override
    public String toString() {
        return "Carrinho{" + "itens=" + itens + '}';
    }
}