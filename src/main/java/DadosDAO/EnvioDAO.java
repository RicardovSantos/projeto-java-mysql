package DadosDAO;

import entradas.Envio;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EnvioDAO {
    private Connection getConn() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost/eletrosantos?useSSL=true", "root", "root");
    }

    public void inserir(Envio e) {
        String sql = "INSERT INTO envios (id_pedido, metodo_envio, codigo_rastreio, data_envio, custo_frete, previsao_entrega) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, e.getIdPedido());
            s.setString(2, e.getMetodoEnvio());
            s.setString(3, e.getCodigoRastreio());
            s.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));
            s.setBigDecimal(5, e.getCustoFrete());
            // Conversão LocalDate -> SQL Date
            s.setDate(6, e.getPrevisaoEntrega() != null ? java.sql.Date.valueOf(e.getPrevisaoEntrega()) : null);

            s.execute();
            System.out.println("✅ Envio registrado!");
        } catch (SQLException ex) { ex.printStackTrace(); }
    }

    public List<Envio> listar() {
        List<Envio> lista = new ArrayList<>();
        try (Connection c = getConn(); ResultSet rs = c.createStatement().executeQuery("SELECT * FROM envios")) {
            while (rs.next()) {
                Envio e = new Envio();
                e.setIdEnvio(rs.getInt("id_envio"));
                e.setIdPedido(rs.getInt("id_pedido"));
                e.setMetodoEnvio(rs.getString("metodo_envio"));
                e.setCodigoRastreio(rs.getString("codigo_rastreio"));
                e.setCustoFrete(rs.getBigDecimal("custo_frete"));
                if(rs.getDate("previsao_entrega") != null)
                    e.setPrevisaoEntrega(rs.getDate("previsao_entrega").toLocalDate());
                lista.add(e);
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return lista;
    }

    public Envio buscarPorId(int id) {
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement("SELECT * FROM envios WHERE id_envio=?")) {
            s.setInt(1, id);
            ResultSet rs = s.executeQuery();
            if (rs.next()) {
                Envio e = new Envio();
                e.setIdEnvio(rs.getInt("id_envio"));
                e.setIdPedido(rs.getInt("id_pedido"));
                e.setMetodoEnvio(rs.getString("metodo_envio"));
                e.setCodigoRastreio(rs.getString("codigo_rastreio"));
                e.setCustoFrete(rs.getBigDecimal("custo_frete"));
                if(rs.getDate("previsao_entrega") != null)
                    e.setPrevisaoEntrega(rs.getDate("previsao_entrega").toLocalDate());
                return e;
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return null;
    }

    public void atualizar(Envio e) {
        String sql = "UPDATE envios SET metodo_envio=?, codigo_rastreio=?, custo_frete=?, previsao_entrega=? WHERE id_envio=?";
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, e.getMetodoEnvio());
            s.setString(2, e.getCodigoRastreio());
            s.setBigDecimal(3, e.getCustoFrete());
            s.setDate(4, e.getPrevisaoEntrega() != null ? java.sql.Date.valueOf(e.getPrevisaoEntrega()) : null);
            s.setInt(5, e.getIdEnvio());
            s.executeUpdate();
            System.out.println("✅ Envio atualizado!");
        } catch (SQLException ex) { ex.printStackTrace(); }
    }
}