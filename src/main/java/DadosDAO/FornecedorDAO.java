package DadosDAO;

import entradas.Fornecedor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FornecedorDAO {

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost/eletrosantos?verifyServerCertificate=false&useSSL=true";
        String usuario = "root";
        String senha = "root";
        return DriverManager.getConnection(url, usuario, senha);
    }

    // --- CREATE ---
    public void inserirFornecedor(Fornecedor f) {
        String sql = "INSERT INTO fornecedores (nome_fornecedor, tel_fornecedor, razao_social, cnpj, email_fornecedor) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, f.getNomeFornecedor());
            stmt.setString(2, f.getTelFornecedor());
            stmt.setString(3, f.getRazaoSocial());
            stmt.setString(4, f.getCnpj());
            stmt.setString(5, f.getEmailFornecedor());

            stmt.executeUpdate();
            System.out.println("✅ Fornecedor cadastrado com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar: " + e.getMessage());
        }
    }

    // --- READ (Listar) ---
    public List<Fornecedor> listarFornecedores() {
        List<Fornecedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM fornecedores";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Fornecedor f = new Fornecedor();
                f.setIdFornecedor(rs.getInt("id_fornecedor"));
                f.setNomeFornecedor(rs.getString("nome_fornecedor"));
                f.setTelFornecedor(rs.getString("tel_fornecedor"));
                f.setRazaoSocial(rs.getString("razao_social"));
                f.setCnpj(rs.getString("cnpj"));
                f.setEmailFornecedor(rs.getString("email_fornecedor"));
                lista.add(f);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar: " + e.getMessage());
        }
        return lista;
    }

    // --- BUSCAR POR ID (Essencial para o Update) ---
    public Fornecedor buscarPorId(int id) {
        String sql = "SELECT * FROM fornecedores WHERE id_fornecedor = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Fornecedor f = new Fornecedor();
                f.setIdFornecedor(rs.getInt("id_fornecedor"));
                f.setNomeFornecedor(rs.getString("nome_fornecedor"));
                f.setTelFornecedor(rs.getString("tel_fornecedor"));
                f.setRazaoSocial(rs.getString("razao_social"));
                f.setCnpj(rs.getString("cnpj"));
                f.setEmailFornecedor(rs.getString("email_fornecedor"));
                return f;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar: " + e.getMessage());
        }
        return null;
    }

    // --- UPDATE ---
    public void atualizarFornecedor(Fornecedor f) {
        String sql = "UPDATE fornecedores SET nome_fornecedor=?, tel_fornecedor=?, razao_social=?, " +
                "cnpj=?, email_fornecedor=? WHERE id_fornecedor=?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, f.getNomeFornecedor());
            stmt.setString(2, f.getTelFornecedor());
            stmt.setString(3, f.getRazaoSocial());
            stmt.setString(4, f.getCnpj());
            stmt.setString(5, f.getEmailFornecedor());

            stmt.setInt(6, f.getIdFornecedor()); // WHERE

            int linhas = stmt.executeUpdate();
            if (linhas > 0) System.out.println("✅ Fornecedor atualizado!");
            else System.out.println("⚠️ Fornecedor não encontrado.");

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    // --- DELETE ---
    public void deletarFornecedor(int id) {
        String sql = "DELETE FROM fornecedores WHERE id_fornecedor=?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();

            if (linhas > 0) System.out.println("✅ Fornecedor excluído!");
            else System.out.println("⚠️ ID não encontrado.");

        } catch (SQLException e) {
            System.err.println("Erro ao excluir (Verifique se há produtos vinculados): " + e.getMessage());
        }
    }
}