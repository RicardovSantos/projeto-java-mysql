package DadosDAO;

import entradas.Cliente;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost/eletrosantos?verifyServerCertificate=false&useSSL=true";
        String usuario = "root";
        String senha = "root";
        return DriverManager.getConnection(url, usuario, senha);
    }

    public void inserirCliente(Cliente cliente) {
        String sql = "INSERT INTO clientes " +
                "(nome, email, senha_hash, cpf, telefone, data_nascimento, data_cadastro) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getEmail());
            stmt.setString(3, cliente.getSenhaHash());
            stmt.setString(4, cliente.getCpf());
            stmt.setString(5, cliente.getTelefone());

            // CONVERSÃO IMPORTANTE: LocalDate (Java) -> Date (SQL)
            if (cliente.getDataNascimento() != null) {
                stmt.setDate(6, java.sql.Date.valueOf(cliente.getDataNascimento()));
            } else {
                stmt.setDate(6, null);
            }

            // Se não tiver data de cadastro, usa a data/hora atual
            if (cliente.getDataCadastro() == null) {
                stmt.setTimestamp(7, Timestamp.valueOf(LocalDateTime.now()));
            } else {
                stmt.setTimestamp(7, cliente.getDataCadastro());
            }

            stmt.execute();
            System.out.println("✅ Cliente cadastrado com sucesso!");

        } catch (SQLException e) {
            System.err.println("❌ Erro ao cadastrar cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }
    // --- R: READ (Select) ---
    public List<Cliente> listarClientes() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM clientes";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setNome(rs.getString("nome"));
                c.setEmail(rs.getString("email"));
                c.setCpf(rs.getString("cpf"));
                c.setTelefone(rs.getString("telefone"));

                // Converter SQL Date para LocalDate
                if (rs.getDate("data_nascimento") != null) {
                    c.setDataNascimento(rs.getDate("data_nascimento").toLocalDate());
                }

                clientes.add(c);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar clientes: " + e.getMessage());
        }
        return clientes;
    }

    // --- U: UPDATE (Atualizar) ---
    public void atualizarCliente(Cliente cliente) {
        String sql = "UPDATE clientes SET nome=?, email=?, cpf=?, telefone=?, data_nascimento=? WHERE id_cliente=?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getEmail());
            stmt.setString(3, cliente.getCpf());
            stmt.setString(4, cliente.getTelefone());

            if (cliente.getDataNascimento() != null) {
                stmt.setDate(5, java.sql.Date.valueOf(cliente.getDataNascimento()));
            } else {
                stmt.setDate(5, null);
            }

            // O ID é o último parâmetro (WHERE id_cliente = ?)
            stmt.setInt(6, cliente.getIdCliente());

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("✅ Cliente atualizado com sucesso!");
            } else {
                System.out.println("⚠️ Cliente não encontrado para atualização.");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar cliente: " + e.getMessage());
        }
    }

    // --- D: DELETE (Excluir) ---
    public void deletarCliente(int idCliente) {
        String sql = "DELETE FROM clientes WHERE id_cliente = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idCliente);

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("✅ Cliente excluído com sucesso!");
            } else {
                System.out.println("⚠️ Cliente não encontrado (ID inválido).");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao excluir cliente (Verifique se ele tem pedidos vinculados): " + e.getMessage());
        }
    }
    // Adicione este método na classe ClienteDAO
    public Cliente buscarPorId(int id) {
        String sql = "SELECT * FROM clientes WHERE id_cliente = ?";
        Cliente c = null;

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                c = new Cliente();
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setNome(rs.getString("nome"));
                c.setEmail(rs.getString("email"));
                c.setCpf(rs.getString("cpf"));
                c.setTelefone(rs.getString("telefone"));
                c.setSenhaHash(rs.getString("senha_hash"));

                if (rs.getDate("data_nascimento") != null) {
                    c.setDataNascimento(rs.getDate("data_nascimento").toLocalDate());
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar cliente: " + e.getMessage());
        }
        return c;
    }
}