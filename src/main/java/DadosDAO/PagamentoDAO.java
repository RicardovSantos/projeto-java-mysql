package DadosDAO;

import entradas.Pagamento;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PagamentoDAO {
    private Connection getConn() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost/eletrosantos?useSSL=true", "root", "root");
    }

    public void inserir(Pagamento p) {
        String sql = "INSERT INTO pagamentos (id_pedido, valor_pagamento, metodo_pagamento, status_pagamento, data_pagamento, transacao_gateway_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, p.getIdPedido());
            s.setBigDecimal(2, p.getValorPagamento());
            s.setString(3, p.getMetodoPagamento());
            s.setString(4, p.getStatusPagamento());
            s.setTimestamp(5, Timestamp.valueOf(LocalDateTime.now()));
            s.setString(6, p.getTransacaoGatewayId());
            s.execute();
            System.out.println("✅ Pagamento registrado!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Pagamento> listar() {
        List<Pagamento> lista = new ArrayList<>();
        try (Connection c = getConn(); ResultSet rs = c.createStatement().executeQuery("SELECT * FROM pagamentos")) {
            while (rs.next()) {
                Pagamento p = new Pagamento();
                p.setIdPagamento(rs.getInt("id_pagamento"));
                p.setIdPedido(rs.getInt("id_pedido"));
                p.setValorPagamento(rs.getBigDecimal("valor_pagamento"));
                p.setMetodoPagamento(rs.getString("metodo_pagamento"));
                p.setStatusPagamento(rs.getString("status_pagamento"));
                lista.add(p);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public Pagamento buscarPorId(int id) {
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement("SELECT * FROM pagamentos WHERE id_pagamento=?")) {
            s.setInt(1, id);
            ResultSet rs = s.executeQuery();
            if (rs.next()) {
                Pagamento p = new Pagamento();
                p.setIdPagamento(rs.getInt("id_pagamento"));
                p.setIdPedido(rs.getInt("id_pedido"));
                p.setValorPagamento(rs.getBigDecimal("valor_pagamento"));
                p.setMetodoPagamento(rs.getString("metodo_pagamento"));
                p.setStatusPagamento(rs.getString("status_pagamento"));
                p.setTransacaoGatewayId(rs.getString("transacao_gateway_id"));
                return p;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public void atualizar(Pagamento p) {
        String sql = "UPDATE pagamentos SET valor_pagamento=?, metodo_pagamento=?, status_pagamento=?, transacao_gateway_id=? WHERE id_pagamento=?";
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setBigDecimal(1, p.getValorPagamento());
            s.setString(2, p.getMetodoPagamento());
            s.setString(3, p.getStatusPagamento());
            s.setString(4, p.getTransacaoGatewayId());
            s.setInt(5, p.getIdPagamento());
            s.executeUpdate();
            System.out.println("✅ Pagamento atualizado!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Deletar segue o padrão dos outros
}