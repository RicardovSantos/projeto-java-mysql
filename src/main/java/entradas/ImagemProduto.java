package entradas;

public class ImagemProduto {
    private int idImagemProduto;
    private int idProduto; // FK
    private int idImagem;  // FK
    private int ordem;

    public ImagemProduto() {}

    // Getters e Setters
    public int getIdImagemProduto() { return idImagemProduto; }
    public void setIdImagemProduto(int idImagemProduto) { this.idImagemProduto = idImagemProduto; }

    public int getIdProduto() { return idProduto; }
    public void setIdProduto(int idProduto) { this.idProduto = idProduto; }

    public int getIdImagem() { return idImagem; }
    public void setIdImagem(int idImagem) { this.idImagem = idImagem; }

    public int getOrdem() { return ordem; }
    public void setOrdem(int ordem) { this.ordem = ordem; }
}