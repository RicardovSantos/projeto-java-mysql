package DadosDAO;

import entradas.Pedido;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {
    private Connection getConn() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost/eletrosantos?useSSL=true", "root", "root");
    }

    public void inserir(Pedido p) {
        String sql = "INSERT INTO pedidos (id_cliente, id_endereco, data_pedido, status_pedido, valor_total) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, p.getIdCliente());
            s.setInt(2, p.getIdEndereco());
            s.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now())); // Data atual
            s.setString(4, "PENDENTE"); // Status inicial padrão
            s.setBigDecimal(5, p.getValorTotal()); // Inicialmente 0 ou calculado
            s.execute();
            System.out.println("✅ Pedido aberto com sucesso!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Pedido> listar() {
        List<Pedido> lista = new ArrayList<>();
        try (Connection c = getConn(); ResultSet rs = c.createStatement().executeQuery("SELECT * FROM pedidos")) {
            while (rs.next()) {
                Pedido p = new Pedido();
                p.setIdPedido(rs.getInt("id_pedido"));
                p.setIdCliente(rs.getInt("id_cliente"));
                p.setStatusPedido(rs.getString("status_pedido"));
                p.setValorTotal(rs.getBigDecimal("valor_total"));
                p.setDataPedido(rs.getTimestamp("data_pedido"));
                lista.add(p);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public Pedido buscarPorId(int id) {
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement("SELECT * FROM pedidos WHERE id_pedido=?")) {
            s.setInt(1, id);
            ResultSet rs = s.executeQuery();
            if (rs.next()) {
                Pedido p = new Pedido();
                p.setIdPedido(rs.getInt("id_pedido"));
                p.setIdCliente(rs.getInt("id_cliente"));
                p.setIdEndereco(rs.getInt("id_endereco"));
                p.setStatusPedido(rs.getString("status_pedido"));
                p.setValorTotal(rs.getBigDecimal("valor_total"));
                return p;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public void atualizar(Pedido p) {
        String sql = "UPDATE pedidos SET id_cliente=?, id_endereco=?, status_pedido=? WHERE id_pedido=?";
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, p.getIdCliente());
            s.setInt(2, p.getIdEndereco());
            s.setString(3, p.getStatusPedido());
            s.setInt(4, p.getIdPedido());
            s.executeUpdate();
            System.out.println("✅ Pedido atualizado!");
        } catch (SQLException e) { e.printStackTrace(); }
    }
}