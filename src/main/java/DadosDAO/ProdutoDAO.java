package DadosDAO;

import entradas.Produto;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class ProdutoDAO {


    private Produto produto;

    // Método para conectar ao banco (Simples para este exemplo)
    private Connection getConnection() throws SQLException {
        // Exemplo usando MySQL
        String url = "jdbc:mysql://localhost/eletrosantos?verifyServerCertificate=false&useSSL=true";
        String usuario = "root"; // Coloque seu usuário
        String senha = "root";       // Coloque sua senha
        return DriverManager.getConnection(url, usuario, senha);
    }

    public void inserirProduto(Produto produto) {
        this.produto = produto;
        String sql = "INSERT INTO produtos " +
                "(nome_produto, descricao, preco, preco_custo, ativo, " +
                "id_categoria, id_marca, id_fornecedor, sku, estoque, data_criacao) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        // Try-with-resources garante que a conexão e o statement fechem automaticamente
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, produto.getNomeProduto());
            stmt.setString(2, produto.getDescricao());
            stmt.setBigDecimal(3, produto.getPreco());
            stmt.setBigDecimal(4, produto.getPrecoCusto());
            stmt.setBoolean(5, produto.isAtivo());

            // Relacionamentos (Chaves Estrangeiras)
            stmt.setInt(6, produto.getIdCategoria());
            stmt.setInt(7, produto.getIdMarca());
            stmt.setInt(8, produto.getIdFornecedor());

            stmt.setString(9, produto.getSku());
            stmt.setInt(10, produto.getEstoque());

            // Define a data atual se não tiver sido definida
            if (produto.getDataCriacao() == null) {
                stmt.setTimestamp(11, Timestamp.valueOf(LocalDateTime.now()));
            } else {
                stmt.setTimestamp(11, produto.getDataCriacao());
            }

            stmt.execute();
            System.out.println("✅ Produto inserido com sucesso!");

        } catch (SQLException e) {
            System.err.println("❌ Erro ao inserir produto: " + e.getMessage());
            e.printStackTrace();
        }
    }
    // --- R: READ (Listar) ---
    public List<Produto> listarProdutos() {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produtos";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Produto p = new Produto();
                p.setIdProduto(rs.getInt("id_produto"));
                p.setNomeProduto(rs.getString("nome_produto"));
                p.setDescricao(rs.getString("descricao"));
                p.setPreco(rs.getBigDecimal("preco"));
                p.setPrecoCusto(rs.getBigDecimal("preco_custo"));
                p.setAtivo(rs.getBoolean("ativo"));
                p.setSku(rs.getString("sku"));
                p.setEstoque(rs.getInt("estoque"));

                // FKs
                p.setIdCategoria(rs.getInt("id_categoria"));
                p.setIdMarca(rs.getInt("id_marca"));
                p.setIdFornecedor(rs.getInt("id_fornecedor"));

                produtos.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar produtos: " + e.getMessage());
        }
        return produtos;
    }

    // --- U: UPDATE (Atualizar) ---
    public void atualizarProduto(Produto p) {
        String sql = "UPDATE produtos SET nome_produto=?, descricao=?, preco=?, preco_custo=?, " +
                "ativo=?, id_categoria=?, id_marca=?, id_fornecedor=?, sku=?, estoque=? " +
                "WHERE id_produto=?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNomeProduto());
            stmt.setString(2, p.getDescricao());
            stmt.setBigDecimal(3, p.getPreco());
            stmt.setBigDecimal(4, p.getPrecoCusto());
            stmt.setBoolean(5, p.isAtivo());

            // FKs
            stmt.setInt(6, p.getIdCategoria());
            stmt.setInt(7, p.getIdMarca());
            stmt.setInt(8, p.getIdFornecedor());

            stmt.setString(9, p.getSku());
            stmt.setInt(10, p.getEstoque());

            // O ID vai no final (WHERE)
            stmt.setInt(11, p.getIdProduto());

            int linhas = stmt.executeUpdate();
            if (linhas > 0) System.out.println("✅ Produto atualizado!");
            else System.out.println("⚠️ Produto não encontrado.");

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    // --- D: DELETE (Excluir) ---
    public void deletarProduto(int id) {
        String sql = "DELETE FROM produtos WHERE id_produto=?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();

            if (linhas > 0) System.out.println("✅ Produto excluído!");
            else System.out.println("⚠️ ID não encontrado.");

        } catch (SQLException e) {
            System.err.println("Erro ao excluir (Verifique itens de pedido vinculados): " + e.getMessage());
        }
    }
    // Método para buscar UM produto específico pelo ID
    public Produto buscarPorId(int id) {
        String sql = "SELECT * FROM produtos WHERE id_produto = ?";
        Produto p = null;

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                p = new Produto();
                p.setIdProduto(rs.getInt("id_produto"));
                p.setNomeProduto(rs.getString("nome_produto"));
                p.setDescricao(rs.getString("descricao"));
                p.setPreco(rs.getBigDecimal("preco"));
                p.setPrecoCusto(rs.getBigDecimal("preco_custo"));
                p.setAtivo(rs.getBoolean("ativo"));
                p.setSku(rs.getString("sku"));
                p.setEstoque(rs.getInt("estoque"));
                p.setIdCategoria(rs.getInt("id_categoria"));
                p.setIdMarca(rs.getInt("id_marca"));
                p.setIdFornecedor(rs.getInt("id_fornecedor"));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar produto: " + e.getMessage());
        }
        return p; // Retorna null se não achar
    }
}

