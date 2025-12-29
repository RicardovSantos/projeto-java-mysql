package test_dados;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class GerenciadorBanco {

    // 1. Dados de conexão (Constantes)
    private static final String url = "jdbc:mysql://localhost/eletrosantos?verifyServerCertificate=false&useSSL=true";
    private static final String usuario = "root";
    private static final String senha = "root";

    // metodo conectar
    public Connection conectar() {
        try {
            return DriverManager.getConnection(url, usuario, senha);
        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
            return null; // Retorna nulo se falhar
        }
    }

    // 3. Método para inserir dados (recebe parâmetros)
    public void inserirCliente(String nome, String email, String cpf, String senha_hash, String telefone, String data_nascimento, String data_cadastro) throws SQLException {
        // O SQL usa "?" como placeholder (segurança contra SQL Injection)
        String sql = "INSERT INTO clientes(nome, email, cpf, senha_hash, telefone, data_nascimento, data_cadastro ) VALUES (?, ?, ?, ?, ?, ?, ?)";

        // try-with-resources: Abre a conexão e o PreparedStatement e fecha ambos automaticamente
        try (Connection conexao = conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            if (conexao == null) {
                System.out.println("não conectou"); // Se não conectou, para por aqui
                return;
            }
            // Substitui os "?" pelos valores reais
            stmt.setString(1, nome);  // 1º interrogação
            stmt.setString(2, email);
            stmt.setString(3, cpf);
            stmt.setString(4, senha_hash);
            stmt.setString(5, telefone);
            stmt.setString(6, data_nascimento);
            stmt.setString(7, data_cadastro);

            // Executa o comando
            stmt.executeUpdate();
            System.out.println("Cliente: " + nome + " inserido com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao inserir: " + e.getMessage());
        }


    }
    // --- SCANNER ---
     public static void main(String[] args) throws SQLException {
        Scanner entrada = new Scanner(System.in);
        GerenciadorBanco banco = new GerenciadorBanco();

        System.out.println("=== SISTEMA ELETRO SANTOS - CADASTRO DE CLIENTES ===");

        System.out.print("\n  Digite o Nome Completo: ");
        String nome = entrada.nextLine();

        System.out.print("\n  Digite o Email: ");
        String email = entrada.nextLine();

        System.out.print("\n  Digite o CPF (somente números): ");
        String cpf = entrada.nextLine();

        System.out.print("\n  Crie uma Senha: ");
        String senhaHash = entrada.nextLine();


        System.out.print("\n  Digite o Telefone: ");
        String telefone = entrada.nextLine();

        // Datas no MySQL: O padrão é ANO-MES-DIA
        System.out.print("\n  Data de Nascimento (ano-mes-dia, ex: 1990-12-31): ");
        String dataNasc = entrada.nextLine();

        System.out.print("\n  Data de Cadastro (ano-mes-dia, ex: 2025-01-01): ");
        String dataCad = entrada.nextLine();

        System.out.println("\n - - - - - - - - Enviando dados para o banco - - - - -  -...");

         // Chamando seu método com os dados capturados
         banco.inserirCliente(nome, email, cpf, senhaHash, telefone, dataNasc, dataCad);

        entrada.close();
    }
}


