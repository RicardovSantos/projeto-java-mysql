package modelos;

import DadosDAO.MarcaDAO;
import entradas.Marca;
import java.util.List;
import java.util.Scanner;

public class MarcaEntrada {

    private final MarcaDAO dao;
    private final Scanner scanner;

    public MarcaEntrada() {
        this.dao = new MarcaDAO();
        this.scanner = new Scanner(System.in);
    }

    public void menuMarca() {
        int opcao = 0;
        do {
            System.out.println("\n=== GESTÃO DE MARCAS ===");
            System.out.println("1. Cadastrar Marca");
            System.out.println("2. Listar Marcas");
            System.out.println("3. Atualizar Marca");
            System.out.println("4. Excluir Marca");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) { opcao = -1; }

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> atualizar();
                case 4 -> excluir();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrar() {
        System.out.println("\n--- NOVA MARCA ---");
        Marca m = new Marca();
        System.out.print("Nome da Marca: ");
        m.setNomeMarca(scanner.nextLine());
        dao.inserir(m);
    }

    private void listar() {
        List<Marca> lista = dao.listar();
        System.out.println("\n--- LISTA DE MARCAS ---");
        System.out.printf("%-5s | %-20s\n", "ID", "NOME");
        System.out.println("---------------------------");
        for (Marca m : lista) {
            System.out.printf("%-5d | %-20s\n", m.getIdMarca(), m.getNomeMarca());
        }
    }

    private void atualizar() {
        listar();
        System.out.print("\nDigite o ID da Marca para editar: ");
        int id = 0;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
            return;
        }

        // Busca no banco para preencher o "valor atual"
        Marca m = dao.buscarPorId(id);

        if (m == null) {
            System.out.println("Marca não encontrada.");
            return;
        }

        System.out.println("\n--- MODO DE EDIÇÃO (Pressione ENTER para manter) ---");

        // Lógica do Enter para manter
        m.setNomeMarca(lerTexto("Nome da Marca", m.getNomeMarca()));

        dao.atualizar(m);
    }

    private void excluir() {
        System.out.print("\nDigite o ID para excluir: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Tem certeza? (S/N): ");
            if (scanner.nextLine().equalsIgnoreCase("S")) {
                dao.deletar(id);
            }
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
        }
    }

    // Auxiliar para ler texto mantendo o valor antigo se der Enter
    private String lerTexto(String label, String valorAtual) {
        System.out.print(label + " [" + valorAtual + "]: ");
        String input = scanner.nextLine();
        return input.isEmpty() ? valorAtual : input;
    }
}