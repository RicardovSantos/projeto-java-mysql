package DadosDAO;

import entradas.ImagemProduto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ImagemProdutoDAO {

    private Connection getConn() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost/eletrosantos?useSSL=true", "root", "root");
    }

    public void inserir(ImagemProduto ip) {
        String sql = "INSERT INTO imagens_produto (id_produto, id_imagem, ordem) VALUES (?, ?, ?)";
        try (Connection conn = getConn(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, ip.getIdProduto());
            stmt.setInt(2, ip.getIdImagem());
            stmt.setInt(3, ip.getOrdem());
            stmt.execute();
            System.out.println("✅ Imagem vinculada ao produto!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<ImagemProduto> listar() {
        List<ImagemProduto> lista = new ArrayList<>();
        try (Connection conn = getConn(); ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM imagens_produto ORDER BY id_produto, ordem")) {
            while (rs.next()) {
                ImagemProduto ip = new ImagemProduto();
                ip.setIdImagemProduto(rs.getInt("id_imagem_produto"));
                ip.setIdProduto(rs.getInt("id_produto"));
                ip.setIdImagem(rs.getInt("id_imagem"));
                ip.setOrdem(rs.getInt("ordem"));
                lista.add(ip);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public ImagemProduto buscarPorId(int id) {
        try (Connection conn = getConn(); PreparedStatement stmt = conn.prepareStatement("SELECT * FROM imagens_produto WHERE id_imagem_produto=?")) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                ImagemProduto ip = new ImagemProduto();
                ip.setIdImagemProduto(rs.getInt("id_imagem_produto"));
                ip.setIdProduto(rs.getInt("id_produto"));
                ip.setIdImagem(rs.getInt("id_imagem"));
                ip.setOrdem(rs.getInt("ordem"));
                return ip;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public void atualizar(ImagemProduto ip) {
        String sql = "UPDATE imagens_produto SET id_produto=?, id_imagem=?, ordem=? WHERE id_imagem_produto=?";
        try (Connection conn = getConn(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, ip.getIdProduto());
            stmt.setInt(2, ip.getIdImagem());
            stmt.setInt(3, ip.getOrdem());
            stmt.setInt(4, ip.getIdImagemProduto());
            stmt.executeUpdate();
            System.out.println("✅ Vínculo atualizado!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deletar(int id) {
        try (Connection conn = getConn(); PreparedStatement stmt = conn.prepareStatement("DELETE FROM imagens_produto WHERE id_imagem_produto=?")) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("✅ Vínculo removido.");
        } catch (SQLException e) { e.printStackTrace(); }
    }
}