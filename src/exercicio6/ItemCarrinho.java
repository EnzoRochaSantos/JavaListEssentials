package exercicio6;

public class ItemCarrinho {
    private final Produto produto;
    private final int quantidade;

    public ItemCarrinho(Produto produto, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public ItemCarrinho comPrecoAtualizado(Dinheiro novoPreco) {
        Produto produtoAtualizado = new Produto(this.produto.getNome(), novoPreco);
        return new ItemCarrinho(produtoAtualizado, this.quantidade);
    }

    @Override
    public String toString() {
        return String.format("Item{produto=%s, quantidade=%d}", produto, quantidade);
    }
}