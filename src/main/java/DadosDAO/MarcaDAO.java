package DadosDAO;
import entradas.Marca;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MarcaDAO {
    private Connection getConn() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost/eletrosantos?useSSL=true", "root", "root");
    }

    public void inserir(Marca m) {
        try (Connection c = getConn(); PreparedStatement s = c.prepareStatement("INSERT INTO marcas (nome_marca) VALUES (?)")) {
            s.setString(1, m.getNomeMarca());
            s.execute();
            System.out.println("✅ Marca inserida!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Marca> listar() {
        List<Marca> l = new ArrayList<>();
        try (Connection c = getConn(); ResultSet rs = c.createStatement().executeQuery("SELECT * FROM marcas")) {
            while (rs.next()) {
                Marca m = new Marca();
                m.setIdMarca(rs.getInt("id_marca"));
                m.setNomeMarca(rs.getString("nome_marca"));
                l.add(m);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return l;
    }
    // Copie e cole isso dentro da classe MarcaDAO:

    public Marca buscarPorId(int id) {
        String sql = "SELECT * FROM marcas WHERE id_marca = ?";
        try (Connection conn = getConn(); // Ou getConnection() dependendo de como vc nomeou
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Marca m = new Marca();
                m.setIdMarca(rs.getInt("id_marca"));
                m.setNomeMarca(rs.getString("nome_marca"));
                return m;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void atualizar(Marca m) {
        String sql = "UPDATE marcas SET nome_marca = ? WHERE id_marca = ?";
        try (Connection conn = getConn();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, m.getNomeMarca());
            stmt.setInt(2, m.getIdMarca());

            stmt.executeUpdate();
            System.out.println("✅ Marca atualizada!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletar(int id) {
        String sql = "DELETE FROM marcas WHERE id_marca = ?";
        try (Connection conn = getConn();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();

            if (linhas > 0) System.out.println("✅ Marca excluída.");
            else System.out.println("⚠️ ID não encontrado.");

        } catch (SQLException e) {
            System.err.println("Erro ao excluir (Pode haver produtos vinculados): " + e.getMessage());
        }
    }
}