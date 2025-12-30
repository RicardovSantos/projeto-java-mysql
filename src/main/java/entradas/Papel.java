package entradas;

public class Papel {
    private int idPapel;
    private String nomePapel;
    private String descricao;

    public Papel() {}

    public int getIdPapel() { return idPapel; }
    public void setIdPapel(int idPapel) { this.idPapel = idPapel; }

    public String getNomePapel() { return nomePapel; }
    public void setNomePapel(String nomePapel) { this.nomePapel = nomePapel; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}