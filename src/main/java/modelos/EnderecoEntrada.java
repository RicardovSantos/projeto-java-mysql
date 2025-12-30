package modelos;

import DadosDAO.EnderecoDAO;
import entradas.Endereco;
import java.util.List;
import java.util.Scanner;

public class EnderecoEntrada {

    private final EnderecoDAO dao;
    private final Scanner scanner;

    public EnderecoEntrada() {
        this.dao = new EnderecoDAO();
        this.scanner = new Scanner(System.in);
    }

    public void menuEndereco() {
        int opcao = 0;
        do {
            System.out.println("\n=== GESTÃO DE ENDEREÇOS ===");
            System.out.println("1. Cadastrar Novo");
            System.out.println("2. Listar Todos");
            System.out.println("3. Atualizar Endereço");
            System.out.println("4. Excluir Endereço");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) { opcao = -1; }

            switch (opcao) {
                case 1 -> cadastrarEndereco();
                case 2 -> listarEnderecos();
                case 3 -> atualizarEndereco();
                case 4 -> excluirEndereco();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrarEndereco() {
        System.out.println("\n--- NOVO ENDEREÇO ---");
        Endereco e = new Endereco();

        System.out.print("ID do Cliente (FK): ");
        e.setIdCliente(Integer.parseInt(scanner.nextLine()));

        System.out.print("Tipo (Residencial/Comercial): "); e.setTipo(scanner.nextLine());
        System.out.print("CEP: "); e.setCep(scanner.nextLine());
        System.out.print("Logradouro (Rua/Av): "); e.setLogradouro(scanner.nextLine());
        System.out.print("Número: "); e.setNumero(scanner.nextLine());
        System.out.print("Complemento: "); e.setComplemento(scanner.nextLine());
        System.out.print("Bairro: "); e.setBairro(scanner.nextLine());
        System.out.print("Cidade: "); e.setCidade(scanner.nextLine());
        System.out.print("Estado (UF): "); e.setEstado(scanner.nextLine());

        dao.inserirEndereco(e);
    }

    private void listarEnderecos() {
        List<Endereco> lista = dao.listarEnderecos();
        System.out.println("\n--- LISTA DE ENDEREÇOS ---");
        System.out.printf("%-5s | %-10s | %-30s | %-10s\n", "ID", "ID CLI", "LOGRADOURO", "CIDADE");
        System.out.println("----------------------------------------------------------------");
        for (Endereco e : lista) {
            System.out.printf("%-5d | %-10d | %-30s | %-10s\n",
                    e.getIdEndereco(), e.getIdCliente(),
                    e.getLogradouro() + ", " + e.getNumero(),
                    e.getCidade() + "-" + e.getEstado());
        }
    }

    private void atualizarEndereco() {
        listarEnderecos();
        System.out.print("\nDigite o ID do Endereço para editar: ");
        int id = Integer.parseInt(scanner.nextLine());

        Endereco e = dao.buscarPorId(id);
        if (e == null) {
            System.out.println("Endereço não encontrado.");
            return;
        }

        System.out.println("\n--- MODO DE EDIÇÃO (Pressione ENTER para manter) ---");

        e.setIdCliente(lerInteiro("ID Cliente", e.getIdCliente()));
        e.setTipo(lerTexto("Tipo", e.getTipo()));
        e.setCep(lerTexto("CEP", e.getCep()));
        e.setLogradouro(lerTexto("Logradouro", e.getLogradouro()));
        e.setNumero(lerTexto("Número", e.getNumero()));
        e.setComplemento(lerTexto("Complemento", e.getComplemento()));
        e.setBairro(lerTexto("Bairro", e.getBairro()));
        e.setCidade(lerTexto("Cidade", e.getCidade()));
        e.setEstado(lerTexto("Estado", e.getEstado()));

        dao.atualizarEndereco(e);
    }

    private void excluirEndereco() {
        System.out.print("\nDigite o ID para excluir: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Tem certeza? (S/N): ");
        if (scanner.nextLine().equalsIgnoreCase("S")) {
            dao.deletarEndereco(id);
        }
    }

    // === AUXILIARES DE LEITURA (String e Int) ===

    private String lerTexto(String label, String valorAtual) {
        String display = (valorAtual == null) ? "" : valorAtual;
        System.out.print(label + " [" + display + "]: ");
        String input = scanner.nextLine();
        return input.isEmpty() ? valorAtual : input;
    }

    private int lerInteiro(String label, int valorAtual) {
        System.out.print(label + " [" + valorAtual + "]: ");
        String input = scanner.nextLine();
        if (input.isEmpty()) return valorAtual;
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Número inválido, mantendo anterior.");
            return valorAtual;
        }
    }
}