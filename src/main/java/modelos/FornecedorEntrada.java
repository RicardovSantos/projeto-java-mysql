package modelos;

import DadosDAO.FornecedorDAO;
import entradas.Fornecedor;
import java.util.List;
import java.util.Scanner;

public class FornecedorEntrada {

    private final FornecedorDAO dao;
    private final Scanner scanner;

    public FornecedorEntrada() {
        this.dao = new FornecedorDAO();
        this.scanner = new Scanner(System.in);
    }

    public void menuFornecedor() {
        int opcao = 0;
        do {
            System.out.println("\n=== GESTÃO DE FORNECEDORES ===");
            System.out.println("1. Cadastrar Novo");
            System.out.println("2. Listar Todos");
            System.out.println("3. Atualizar Fornecedor");
            System.out.println("4. Excluir Fornecedor");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) { opcao = -1; }

            switch (opcao) {
                case 1 -> cadastrarFornecedor();
                case 2 -> listarFornecedores();
                case 3 -> atualizarFornecedor();
                case 4 -> excluirFornecedor();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrarFornecedor() {
        System.out.println("\n--- NOVO FORNECEDOR ---");
        Fornecedor f = new Fornecedor();

        System.out.print("Nome Fantasia: ");
        f.setNomeFornecedor(scanner.nextLine());

        System.out.print("Razão Social: ");
        f.setRazaoSocial(scanner.nextLine());

        System.out.print("CNPJ: ");
        f.setCnpj(scanner.nextLine());

        System.out.print("Telefone: ");
        f.setTelFornecedor(scanner.nextLine());

        System.out.print("E-mail: ");
        f.setEmailFornecedor(scanner.nextLine());

        dao.inserirFornecedor(f);
    }

    private void listarFornecedores() {
        List<Fornecedor> lista = dao.listarFornecedores();
        System.out.println("\n--- LISTA DE FORNECEDORES ---");
        System.out.printf("%-5s | %-20s | %-18s | %-15s\n", "ID", "NOME", "CNPJ", "TELEFONE");
        System.out.println("--------------------------------------------------------------------");
        for (Fornecedor f : lista) {
            System.out.printf("%-5d | %-20s | %-18s | %-15s\n",
                    f.getIdFornecedor(),
                    f.getNomeFornecedor(),
                    (f.getCnpj() == null ? "" : f.getCnpj()),
                    f.getTelFornecedor());
        }
    }

    private void atualizarFornecedor() {
        listarFornecedores();
        System.out.print("\nDigite o ID do Fornecedor para editar: ");
        int id = 0;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
            return;
        }

        Fornecedor f = dao.buscarPorId(id);
        if (f == null) {
            System.out.println("Fornecedor não encontrado.");
            return;
        }

        System.out.println("\n--- MODO DE EDIÇÃO (Pressione ENTER para manter) ---");

        f.setNomeFornecedor(lerTexto("Nome Fantasia", f.getNomeFornecedor()));
        f.setRazaoSocial(lerTexto("Razão Social", f.getRazaoSocial()));
        f.setCnpj(lerTexto("CNPJ", f.getCnpj()));
        f.setTelFornecedor(lerTexto("Telefone", f.getTelFornecedor()));
        f.setEmailFornecedor(lerTexto("E-mail", f.getEmailFornecedor()));

        dao.atualizarFornecedor(f);
    }

    private void excluirFornecedor() {
        System.out.print("\nDigite o ID para excluir: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Tem certeza? (S/N): ");
        if (scanner.nextLine().equalsIgnoreCase("S")) {
            dao.deletarFornecedor(id);
        }
    }

    // === AUXILIAR DE LEITURA ===
    private String lerTexto(String label, String valorAtual) {
        String display = (valorAtual == null) ? "" : valorAtual;
        System.out.print(label + " [" + display + "]: ");
        String input = scanner.nextLine();
        return input.isEmpty() ? valorAtual : input;
    }
}