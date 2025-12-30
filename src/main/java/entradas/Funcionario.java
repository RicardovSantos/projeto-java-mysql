package entradas;
import java.sql.Timestamp;

public class Funcionario {
    private int idFuncionario;
    private int idPapel; // FK
    private String nome;
    private String email;
    private String senha;
    private String telFuncionario;
    private Timestamp dataCadastro;
    private boolean ativo;

    public Funcionario() {}

    // Getters e Setters
    public int getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) { this.idFuncionario = idFuncionario; }

    public int getIdPapel() { return idPapel; }
    public void setIdPapel(int idPapel) { this.idPapel = idPapel; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getTelFuncionario() { return telFuncionario; }
    public void setTelFuncionario(String telFuncionario) { this.telFuncionario = telFuncionario; }

    public Timestamp getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(Timestamp dataCadastro) { this.dataCadastro = dataCadastro; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}