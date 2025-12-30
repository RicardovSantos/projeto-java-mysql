package DadosDAO;

import entradas.Imagem;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ImagemDAO {

    private Connection getConn() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost/eletrosantos?useSSL=true", "root", "root");
    }

    // CREATE
    public void inserir(Imagem img) {
        String sql = "INSERT INTO imagens (url_imagem, descricao_alt) VALUES (?, ?)";
        try (Connection conn = getConn(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, img.getUrlImagem());
            stmt.setString(2, img.getDescricaoAlt());
            stmt.execute();
            System.out.println("✅ Imagem cadastrada na galeria!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // READ
    public List<Imagem> listar() {
        List<Imagem> lista = new ArrayList<>();
        try (Connection conn = getConn(); ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM imagens")) {
            while (rs.next()) {
                Imagem img = new Imagem();
                img.setIdImagem(rs.getInt("id_imagem"));
                img.setUrlImagem(rs.getString("url_imagem"));
                img.setDescricaoAlt(rs.getString("descricao_alt"));
                lista.add(img);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    // BUSCAR POR ID (Para Update)
    public Imagem buscarPorId(int id) {
        try (Connection conn = getConn(); PreparedStatement stmt = conn.prepareStatement("SELECT * FROM imagens WHERE id_imagem=?")) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Imagem img = new Imagem();
                img.setIdImagem(rs.getInt("id_imagem"));
                img.setUrlImagem(rs.getString("url_imagem"));
                img.setDescricaoAlt(rs.getString("descricao_alt"));
                return img;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    // UPDATE
    public void atualizar(Imagem img) {
        String sql = "UPDATE imagens SET url_imagem=?, descricao_alt=? WHERE id_imagem=?";
        try (Connection conn = getConn(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, img.getUrlImagem());
            stmt.setString(2, img.getDescricaoAlt());
            stmt.setInt(3, img.getIdImagem());
            stmt.executeUpdate();
            System.out.println("✅ Dados da imagem atualizados!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // DELETE
    public void deletar(int id) {
        try (Connection conn = getConn(); PreparedStatement stmt = conn.prepareStatement("DELETE FROM imagens WHERE id_imagem=?")) {
            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();
            if(linhas > 0) System.out.println("✅ Imagem excluída.");
            else System.out.println("⚠️ ID não encontrado.");
        } catch (SQLException e) {
            System.err.println("Erro: Verifique se esta imagem está vinculada a algum produto.");
        }
    }
}