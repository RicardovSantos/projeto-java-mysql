package DadosDAO;

import entradas.Funcionario;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost/eletrosantos?verifyServerCertificate=false&useSSL=true";
        String usuario = "root";
        String senha = "root";
        return DriverManager.getConnection(url, usuario, senha);
    }

    public void inserirFuncionario(Funcionario f) {
        String sql = "INSERT INTO funcionarios (id_papel, nome, email, senha, tel_funcionario, data_cadastro, ativo) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, f.getIdPapel());
            stmt.setString(2, f.getNome());
            stmt.setString(3, f.getEmail());
            stmt.setString(4, f.getSenha());
            stmt.setString(5, f.getTelFuncionario());
            // Se data nula, coloca agora
            stmt.setTimestamp(6, f.getDataCadastro() == null ? Timestamp.valueOf(LocalDateTime.now()) : f.getDataCadastro());
            stmt.setBoolean(7, f.isAtivo());

            stmt.execute();
            System.out.println("✅ Funcionário cadastrado!");
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar: " + e.getMessage());
        }
    }

    public List<Funcionario> listarFuncionarios() {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM funcionarios";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setIdFuncionario(rs.getInt("id_funcionario"));
                f.setIdPapel(rs.getInt("id_papel"));
                f.setNome(rs.getString("nome"));
                f.setEmail(rs.getString("email"));
                f.setTelFuncionario(rs.getString("tel_funcionario"));
                f.setAtivo(rs.getBoolean("ativo"));
                lista.add(f);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar: " + e.getMessage());
        }
        return lista;
    }

    public Funcionario buscarPorId(int id) {
        String sql = "SELECT * FROM funcionarios WHERE id_funcionario = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Funcionario f = new Funcionario();
                f.setIdFuncionario(rs.getInt("id_funcionario"));
                f.setIdPapel(rs.getInt("id_papel"));
                f.setNome(rs.getString("nome"));
                f.setEmail(rs.getString("email"));
                f.setSenha(rs.getString("senha"));
                f.setTelFuncionario(rs.getString("tel_funcionario"));
                f.setAtivo(rs.getBoolean("ativo"));
                return f;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar: " + e.getMessage());
        }
        return null;
    }

    public void atualizarFuncionario(Funcionario f) {
        String sql = "UPDATE funcionarios SET id_papel=?, nome=?, email=?, senha=?, tel_funcionario=?, ativo=? WHERE id_funcionario=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, f.getIdPapel());
            stmt.setString(2, f.getNome());
            stmt.setString(3, f.getEmail());
            stmt.setString(4, f.getSenha());
            stmt.setString(5, f.getTelFuncionario());
            stmt.setBoolean(6, f.isAtivo());
            stmt.setInt(7, f.getIdFuncionario());

            int linhas = stmt.executeUpdate();
            if (linhas > 0) System.out.println("✅ Funcionário atualizado!");
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    public void deletarFuncionario(int id) {
        String sql = "DELETE FROM funcionarios WHERE id_funcionario=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();
            if (linhas > 0) System.out.println("✅ Funcionário excluído.");
            else System.out.println("⚠️ ID não encontrado.");
        } catch (SQLException e) {
            System.err.println("Erro ao excluir: " + e.getMessage());
        }
    }
}