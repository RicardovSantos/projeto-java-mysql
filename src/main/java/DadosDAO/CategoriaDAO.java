package DadosDAO;

import entradas.Categoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {
    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost/eletrosantos?verifyServerCertificate=false&useSSL=true";
        return DriverManager.getConnection(url, "root", "root");
    }

    public void inserir(Categoria c) {
        String sql = "INSERT INTO categorias (nome_categoria, descricao) VALUES (?, ?)";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, c.getNomeCategoria());
            stmt.setString(2, c.getDescricao());
            stmt.execute();
            System.out.println("✅ Categoria criada!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Categoria> listar() {
        List<Categoria> lista = new ArrayList<>();
        try (Connection conn = getConnection(); ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM categorias")) {
            while (rs.next()) {
                Categoria c = new Categoria();
                c.setIdCategoria(rs.getInt("id_categoria"));
                c.setNomeCategoria(rs.getString("nome_categoria"));
                c.setDescricao(rs.getString("descricao"));
                lista.add(c);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public Categoria buscarPorId(int id) {
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement("SELECT * FROM categorias WHERE id_categoria=?")) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Categoria c = new Categoria();
                c.setIdCategoria(rs.getInt("id_categoria"));
                c.setNomeCategoria(rs.getString("nome_categoria"));
                c.setDescricao(rs.getString("descricao"));
                return c;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public void atualizar(Categoria c) {
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement("UPDATE categorias SET nome_categoria=?, descricao=? WHERE id_categoria=?")) {
            stmt.setString(1, c.getNomeCategoria());
            stmt.setString(2, c.getDescricao());
            stmt.setInt(3, c.getIdCategoria());
            stmt.executeUpdate();
            System.out.println("✅ Categoria atualizada!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deletar(int id) {
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement("DELETE FROM categorias WHERE id_categoria=?")) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("✅ Categoria excluída.");
        } catch (SQLException e) { System.out.println("Erro: Verifique produtos vinculados."); }
    }
}