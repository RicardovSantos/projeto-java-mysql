package DadosDAO;

import entradas.Endereco;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnderecoDAO {

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost/eletrosantos?verifyServerCertificate=false&useSSL=true";
        String usuario = "root";
        String senha = "root";
        return DriverManager.getConnection(url, usuario, senha);
    }

    // --- CREATE ---
    public void inserirEndereco(Endereco e) {
        String sql = "INSERT INTO enderecos (id_cliente, logradouro, numero, complemento, bairro, cidade, estado, cep, tipo) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, e.getIdCliente());
            stmt.setString(2, e.getLogradouro());
            stmt.setString(3, e.getNumero());
            stmt.setString(4, e.getComplemento());
            stmt.setString(5, e.getBairro());
            stmt.setString(6, e.getCidade());
            stmt.setString(7, e.getEstado());
            stmt.setString(8, e.getCep());
            stmt.setString(9, e.getTipo());

            stmt.execute();
            System.out.println("✅ Endereço cadastrado!");
        } catch (SQLException ex) {
            System.err.println("Erro ao inserir: " + ex.getMessage());
        }
    }

    // --- READ (Listar) ---
    public List<Endereco> listarEnderecos() {
        List<Endereco> lista = new ArrayList<>();
        String sql = "SELECT * FROM enderecos";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Endereco e = new Endereco();
                e.setIdEndereco(rs.getInt("id_endereco"));
                e.setIdCliente(rs.getInt("id_cliente"));
                e.setLogradouro(rs.getString("logradouro"));
                e.setNumero(rs.getString("numero"));
                e.setComplemento(rs.getString("complemento"));
                e.setBairro(rs.getString("bairro"));
                e.setCidade(rs.getString("cidade"));
                e.setEstado(rs.getString("estado"));
                e.setCep(rs.getString("cep"));
                e.setTipo(rs.getString("tipo"));
                lista.add(e);
            }
        } catch (SQLException ex) {
            System.err.println("Erro ao listar: " + ex.getMessage());
        }
        return lista;
    }

    // --- BUSCAR POR ID (Para Update) ---
    public Endereco buscarPorId(int id) {
        String sql = "SELECT * FROM enderecos WHERE id_endereco = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Endereco e = new Endereco();
                e.setIdEndereco(rs.getInt("id_endereco"));
                e.setIdCliente(rs.getInt("id_cliente"));
                e.setLogradouro(rs.getString("logradouro"));
                e.setNumero(rs.getString("numero"));
                e.setComplemento(rs.getString("complemento"));
                e.setBairro(rs.getString("bairro"));
                e.setCidade(rs.getString("cidade"));
                e.setEstado(rs.getString("estado"));
                e.setCep(rs.getString("cep"));
                e.setTipo(rs.getString("tipo"));
                return e;
            }
        } catch (SQLException ex) {
            System.err.println("Erro ao buscar: " + ex.getMessage());
        }
        return null;
    }

    // --- UPDATE ---
    public void atualizarEndereco(Endereco e) {
        String sql = "UPDATE enderecos SET id_cliente=?, logradouro=?, numero=?, complemento=?, " +
                "bairro=?, cidade=?, estado=?, cep=?, tipo=? WHERE id_endereco=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, e.getIdCliente());
            stmt.setString(2, e.getLogradouro());
            stmt.setString(3, e.getNumero());
            stmt.setString(4, e.getComplemento());
            stmt.setString(5, e.getBairro());
            stmt.setString(6, e.getCidade());
            stmt.setString(7, e.getEstado());
            stmt.setString(8, e.getCep());
            stmt.setString(9, e.getTipo());

            stmt.setInt(10, e.getIdEndereco()); // WHERE

            stmt.executeUpdate();
            System.out.println("✅ Endereço atualizado!");
        } catch (SQLException ex) {
            System.err.println("Erro ao atualizar: " + ex.getMessage());
        }
    }

    // --- DELETE ---
    public void deletarEndereco(int id) {
        String sql = "DELETE FROM enderecos WHERE id_endereco=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();
            if (linhas > 0) System.out.println("✅ Endereço excluído.");
            else System.out.println("⚠️ ID não encontrado.");
        } catch (SQLException ex) {
            System.err.println("Erro ao excluir: " + ex.getMessage());
        }
    }
}