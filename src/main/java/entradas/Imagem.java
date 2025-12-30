package entradas;

public class Imagem {
    private int idImagem;
    private String urlImagem;
    private String descricaoAlt;

    public Imagem() {}

    // Getters e Setters
    public int getIdImagem() { return idImagem; }
    public void setIdImagem(int idImagem) { this.idImagem = idImagem; }

    public String getUrlImagem() { return urlImagem; }
    public void setUrlImagem(String urlImagem) { this.urlImagem = urlImagem; }

    public String getDescricaoAlt() { return descricaoAlt; }
    public void setDescricaoAlt(String descricaoAlt) { this.descricaoAlt = descricaoAlt; }
}