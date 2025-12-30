package DadosDAO;

import entradas.Papel;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PapelDAO {

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost/eletrosantos?verifyServerCertificate=false&useSSL=true";
        String usuario = "root";
        String senha = "root";
        return DriverManager.getConnection(url, usuario, senha);
    }

    public void inserirPapel(Papel p) {
        String sql = "INSERT INTO papeis (nome_papel, descricao) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNomePapel());
            stmt.setString(2, p.getDescricao());
            stmt.execute();
            System.out.println("✅ Papel criado com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao criar papel: " + e.getMessage());
        }
    }

    public List<Papel> listarPapeis() {
        List<Papel> lista = new ArrayList<>();
        String sql = "SELECT * FROM papeis";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Papel p = new Papel();
                p.setIdPapel(rs.getInt("id_papel"));
                p.setNomePapel(rs.getString("nome_papel"));
                p.setDescricao(rs.getString("descricao"));
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar: " + e.getMessage());
        }
        return lista;
    }

    public Papel buscarPorId(int id) {
        String sql = "SELECT * FROM papeis WHERE id_papel = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Papel p = new Papel();
                p.setIdPapel(rs.getInt("id_papel"));
                p.setNomePapel(rs.getString("nome_papel"));
                p.setDescricao(rs.getString("descricao"));
                return p;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar: " + e.getMessage());
        }
        return null;
    }

    public void atualizarPapel(Papel p) {
        String sql = "UPDATE papeis SET nome_papel=?, descricao=? WHERE id_papel=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNomePapel());
            stmt.setString(2, p.getDescricao());
            stmt.setInt(3, p.getIdPapel());
            int linhas = stmt.executeUpdate();
            if (linhas > 0) System.out.println("✅ Papel atualizado!");
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    public void deletarPapel(int id) {
        String sql = "DELETE FROM papeis WHERE id_papel=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();
            if (linhas > 0) System.out.println("✅ Papel excluído.");
            else System.out.println("⚠️ ID não encontrado (pode ter funcionários vinculados).");
        } catch (SQLException e) {
            System.err.println("Erro ao excluir: " + e.getMessage());
        }
    }
}