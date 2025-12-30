package modelos;

import DadosDAO.ClienteDAO;
import entradas.Cliente;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class ClienteEntrada {

    private final ClienteDAO clienteDAO;
    private final Scanner scanner;

    public ClienteEntrada() {
        this.clienteDAO = new ClienteDAO();
        this.scanner = new Scanner(System.in);
    }

    // --- MENU PRINCIPAL DE CLIENTES ---
    public void menuCliente() {
        int opcao = 0;
        do {
            System.out.println("\n=== GESTÃO DE CLIENTES ===");
            System.out.println("1. Cadastrar Novo");
            System.out.println("2. Listar Todos");
            System.out.println("3. Atualizar Dados");
            System.out.println("4. Excluir Cliente");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            switch (opcao) {
                case 1 -> cadastrarClienteConsole();
                case 2 -> listarClientesConsole();
                case 3 -> atualizarClienteConsole();
                case 4 -> excluirClienteConsole();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    // CREATE
    public void cadastrarClienteConsole() {
        // ... (Mantenha o código que você já tinha aqui, só mudei para private para encapsular) ...
        // Se precisar que eu repita o código de cadastro, me avise.
        // Apenas lembre de usar "this.scanner" em vez de criar "new Scanner"
        System.out.println("... (Lógica de cadastro existente) ...");
        // Dica: Chame o método que fizemos na resposta anterior aqui
        this.realizarCadastro();
    }

    // Método auxiliar com a lógica de cadastro que fizemos antes
    public void realizarCadastro() {
        Cliente c = new Cliente();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.print("Nome: "); c.setNome(scanner.nextLine());
        System.out.print("Email: "); c.setEmail(scanner.nextLine());
        System.out.print("Senha: "); c.setSenhaHash(scanner.nextLine());
        System.out.print("CPF: "); c.setCpf(scanner.nextLine());
        System.out.print("Telefone: "); c.setTelefone(scanner.nextLine());

        System.out.print("Data Nasc (dd/MM/yyyy): ");
        try {
            c.setDataNascimento(LocalDate.parse(scanner.nextLine(), formatter));
        } catch (Exception e) {
            c.setDataNascimento(null);
        }

        clienteDAO.inserirCliente(c);
    }

    // READ
    private void listarClientesConsole() {
        List<Cliente> lista = clienteDAO.listarClientes();

        System.out.println("\n--- LISTA DE CLIENTES ---");
        // Cabeçalho formatado
        System.out.printf("%-5s | %-20s | %-15s | %-15s\n", "ID", "NOME", "CPF", "EMAIL");
        System.out.println("----------------------------------------------------------------");

        for (Cliente c : lista) {
            System.out.printf("%-5d | %-20s | %-15s | %-15s\n",
                    c.getIdCliente(),
                    c.getNome(),
                    c.getCpf(),
                    c.getEmail());
        }
    }

    // Método UPDATE com "valor padrão"
    private void atualizarClienteConsole() {
        listarClientesConsole();
        System.out.print("\nDigite o ID do cliente que deseja atualizar: ");
        int id = 0;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
            return;
        }

        // 1. Busca os dados atuais
        Cliente c = clienteDAO.buscarPorId(id);

        if (c == null) {
            System.out.println("❌ Cliente não encontrado!");
            return;
        }

        System.out.println("\n--- MODO DE EDIÇÃO (Pressione ENTER para manter o valor atual) ---");

        // 2. Edita campo a campo
        c.setNome(lerTexto("Nome", c.getNome()));
        c.setEmail(lerTexto("Email", c.getEmail()));

        // Se quiser permitir editar senha, descomente:
        // c.setSenhaHash(lerTexto("Senha", c.getSenhaHash()));

        c.setCpf(lerTexto("CPF", c.getCpf()));
        c.setTelefone(lerTexto("Telefone", c.getTelefone()));

        // Data tem um tratamento especial
        c.setDataNascimento(lerData("Data Nasc", c.getDataNascimento()));

        // 3. Salva no banco
        clienteDAO.atualizarCliente(c);
    }

    // ========================================================
    // MÉTODOS AUXILIARES
    // ========================================================

    // Auxiliar para Texto
    private String lerTexto(String campo, String valorAtual) {
        // Se o valorAtual for null, mostramos vazio
        String mostrar = (valorAtual == null) ? "" : valorAtual;

        System.out.print(campo + " [" + mostrar + "]: ");
        String entrada = scanner.nextLine();

        // Se enter vazio, retorna o antigo. Se digitou, retorna o novo.
        return entrada.isEmpty() ? valorAtual : entrada;
    }

    // Auxiliar Especial para Data (LocalDate)
    private LocalDate lerData(String campo, LocalDate valorAtual) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Formata a data atual para mostrar ao usuário (ex: 25/12/2000)
        String dataFormatada = (valorAtual != null) ? valorAtual.format(formatter) : "Sem data";

        System.out.print(campo + " [" + dataFormatada + "]: ");
        String entrada = scanner.nextLine();

        if (entrada.isEmpty()) {
            return valorAtual; // Mantém a data antiga
        }

        try {
            // Tenta converter o que o usuário digitou
            return LocalDate.parse(entrada, formatter);
        } catch (DateTimeParseException e) {
            System.out.println("⚠️ Data inválida (" + entrada + "). Mantendo a data anterior.");
            return valorAtual;
        }
    }

    // DELETE
    private void excluirClienteConsole() {
        System.out.print("\nDigite o ID do cliente para EXCLUIR: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Tem certeza? (S/N): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("S")) {
            clienteDAO.deletarCliente(id);
        } else {
            System.out.println("Operação cancelada.");
        }
    }
}







