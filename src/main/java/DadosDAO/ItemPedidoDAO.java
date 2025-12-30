package DadosDAO;

import entradas.ItemPedido;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemPedidoDAO {
    private Connection getConn() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost/eletrosantos?useSSL=true", "root", "root");
    }

    public void inserir(ItemPedido i) {
        String sql = "INSERT INTO itens_pedido (id_pedido, id_produto, quantidade, preco_unitario) VALUES (?, ?, ?, ?)";
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, i.getIdPedido());
            s.setInt(2, i.getIdProduto());
            s.setInt(3, i.getQuantidade());
            s.setBigDecimal(4, i.getPrecoUnitario());
            s.execute();
            System.out.println("✅ Item adicionado ao pedido!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<ItemPedido> listarPorPedido(int idPedido) {
        List<ItemPedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM itens_pedido WHERE id_pedido = ?";
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, idPedido);
            ResultSet rs = s.executeQuery();
            while (rs.next()) {
                ItemPedido i = new ItemPedido();
                i.setIdItemPedido(rs.getInt("id_itens_pedido"));
                i.setIdPedido(rs.getInt("id_pedido"));
                i.setIdProduto(rs.getInt("id_produto"));
                i.setQuantidade(rs.getInt("quantidade"));
                i.setPrecoUnitario(rs.getBigDecimal("preco_unitario"));
                lista.add(i);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public ItemPedido buscarPorId(int id) {
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement("SELECT * FROM itens_pedido WHERE id_itens_pedido=?")) {
            s.setInt(1, id);
            ResultSet rs = s.executeQuery();
            if (rs.next()) {
                ItemPedido i = new ItemPedido();
                i.setIdItemPedido(rs.getInt("id_itens_pedido"));
                i.setIdPedido(rs.getInt("id_pedido"));
                i.setIdProduto(rs.getInt("id_produto"));
                i.setQuantidade(rs.getInt("quantidade"));
                i.setPrecoUnitario(rs.getBigDecimal("preco_unitario"));
                return i;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public void atualizar(ItemPedido i) {
        String sql = "UPDATE itens_pedido SET id_pedido=?, id_produto=?, quantidade=?, preco_unitario=? WHERE id_itens_pedido=?";
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, i.getIdPedido());
            s.setInt(2, i.getIdProduto());
            s.setInt(3, i.getQuantidade());
            s.setBigDecimal(4, i.getPrecoUnitario());
            s.setInt(5, i.getIdItemPedido());
            s.executeUpdate();
            System.out.println("✅ Item atualizado!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deletar(int id) {
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement("DELETE FROM itens_pedido WHERE id_itens_pedido=?")) {
            s.setInt(1, id);
            s.executeUpdate();
            System.out.println("✅ Item removido.");
        } catch (SQLException e) { e.printStackTrace(); }
    }
}