package entradas;

public class Fornecedor {
    private int idFornecedor;
    private String nomeFornecedor;
    private String telFornecedor;
    private String razaoSocial;
    private String cnpj;
    private String emailFornecedor;

    public Fornecedor() {}

    // Getters e Setters
    public int getIdFornecedor() { return idFornecedor; }
    public void setIdFornecedor(int idFornecedor) { this.idFornecedor = idFornecedor; }

    public String getNomeFornecedor() { return nomeFornecedor; }
    public void setNomeFornecedor(String nomeFornecedor) { this.nomeFornecedor = nomeFornecedor; }

    public String getTelFornecedor() { return telFornecedor; }
    public void setTelFornecedor(String telFornecedor) { this.telFornecedor = telFornecedor; }

    public String getRazaoSocial() { return razaoSocial; }
    public void setRazaoSocial(String razaoSocial) { this.razaoSocial = razaoSocial; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public String getEmailFornecedor() { return emailFornecedor; }
    public void setEmailFornecedor(String emailFornecedor) { this.emailFornecedor = emailFornecedor; }
}