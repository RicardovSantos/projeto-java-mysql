package DadosDAO;

import entradas.Carrinho;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CarrinhoDAO {

    private Connection getConn() throws SQLException {
        // Ajuste sua url/senha conforme necessário
        return DriverManager.getConnection("jdbc:mysql://localhost/eletrosantos?useSSL=true", "root", "root");
    }

    // --- CREATE ---
    public void inserir(Carrinho c) {
        String sql = "INSERT INTO carrinhos (id_cliente, id_produto, quantidade, data_adicao) VALUES (?, ?, ?, ?)";

        try (Connection conn = getConn();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, c.getIdCliente());
            stmt.setInt(2, c.getIdProduto());
            stmt.setInt(3, c.getQuantidade());
            // Define a data/hora atual automaticamente
            stmt.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));

            stmt.execute();
            System.out.println("✅ Item adicionado ao carrinho!");

        } catch (SQLException e) {
            System.err.println("Erro ao inserir: " + e.getMessage());
        }
    }

    // --- READ ---
    public List<Carrinho> listar() {
        List<Carrinho> lista = new ArrayList<>();
        String sql = "SELECT * FROM carrinhos";

        try (Connection conn = getConn();
             ResultSet rs = conn.createStatement().executeQuery(sql)) {

            while (rs.next()) {
                Carrinho c = new Carrinho();
                c.setIdCarrinho(rs.getInt("id_carrinho"));
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setIdProduto(rs.getInt("id_produto"));
                c.setQuantidade(rs.getInt("quantidade"));
                c.setDataAdicao(rs.getTimestamp("data_adicao"));
                lista.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // --- BUSCAR POR ID (Para Edição) ---
    public Carrinho buscarPorId(int id) {
        String sql = "SELECT * FROM carrinhos WHERE id_carrinho = ?";
        try (Connection conn = getConn();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Carrinho c = new Carrinho();
                c.setIdCarrinho(rs.getInt("id_carrinho"));
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setIdProduto(rs.getInt("id_produto"));
                c.setQuantidade(rs.getInt("quantidade"));
                c.setDataAdicao(rs.getTimestamp("data_adicao"));
                return c;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // --- UPDATE ---
    public void atualizar(Carrinho c) {
        // Geralmente não mudamos a data de adição na edição, apenas a quantidade ou produto
        String sql = "UPDATE carrinhos SET id_cliente=?, id_produto=?, quantidade=? WHERE id_carrinho=?";

        try (Connection conn = getConn();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, c.getIdCliente());
            stmt.setInt(2, c.getIdProduto());
            stmt.setInt(3, c.getQuantidade());
            stmt.setInt(4, c.getIdCarrinho()); // WHERE

            stmt.executeUpdate();
            System.out.println("✅ Carrinho atualizado!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // --- DELETE ---
    public void deletar(int id) {
        String sql = "DELETE FROM carrinhos WHERE id_carrinho=?";
        try (Connection conn = getConn();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();

            if (linhas > 0) System.out.println("✅ Item removido do carrinho.");
            else System.out.println("⚠️ ID não encontrado.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}