package entradas;

import java.sql.Timestamp;

public class Carrinho {
    private int idCarrinho;
    private int idCliente; // FK
    private int idProduto; // FK
    private int quantidade;
    private Timestamp dataAdicao;

    public Carrinho() {}

    // Getters e Setters
    public int getIdCarrinho() { return idCarrinho; }
    public void setIdCarrinho(int idCarrinho) { this.idCarrinho = idCarrinho; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getIdProduto() { return idProduto; }
    public void setIdProduto(int idProduto) { this.idProduto = idProduto; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public Timestamp getDataAdicao() { return dataAdicao; }
    public void setDataAdicao(Timestamp dataAdicao) { this.dataAdicao = dataAdicao; }
}