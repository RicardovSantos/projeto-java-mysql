package entradas;
import java.math.BigDecimal;

public class ItemPedido {
    private int idItemPedido;
    private int idPedido;  // FK
    private int idProduto; // FK
    private int quantidade;
    private BigDecimal precoUnitario;

    public ItemPedido() {}

    // Getters e Setters
    public int getIdItemPedido() { return idItemPedido; }
    public void setIdItemPedido(int idItemPedido) { this.idItemPedido = idItemPedido; }

    public int getIdPedido() { return idPedido; }
    public void setIdPedido(int idPedido) { this.idPedido = idPedido; }

    public int getIdProduto() { return idProduto; }
    public void setIdProduto(int idProduto) { this.idProduto = idProduto; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public BigDecimal getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(BigDecimal precoUnitario) { this.precoUnitario = precoUnitario; }
}