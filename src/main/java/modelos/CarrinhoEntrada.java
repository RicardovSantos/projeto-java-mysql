package modelos;

import DadosDAO.CarrinhoDAO;
import entradas.Carrinho;
import java.util.List;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public class CarrinhoEntrada {

    private final CarrinhoDAO dao;
    private final Scanner scanner;

    public CarrinhoEntrada() {
        this.dao = new CarrinhoDAO();
        this.scanner = new Scanner(System.in);
    }

    public void menuCarrinho() {
        int opcao = 0;
        do {
            System.out.println("\n=== GESTÃO DE CARRINHO DE COMPRAS ===");
            System.out.println("1. Adicionar Item");
            System.out.println("2. Listar Itens no Carrinho");
            System.out.println("3. Atualizar Item (Qtd/Produto)");
            System.out.println("4. Remover Item");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) { opcao = -1; }

            switch (opcao) {
                case 1 -> adicionar();
                case 2 -> listar();
                case 3 -> atualizar();
                case 4 -> remover();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void adicionar() {
        System.out.println("\n--- ADICIONAR AO CARRINHO ---");
        Carrinho c = new Carrinho();

        System.out.print("ID do Cliente: ");
        c.setIdCliente(Integer.parseInt(scanner.nextLine()));

        System.out.print("ID do Produto: ");
        c.setIdProduto(Integer.parseInt(scanner.nextLine()));

        System.out.print("Quantidade: ");
        c.setQuantidade(Integer.parseInt(scanner.nextLine()));

        // Data é automática no DAO
        dao.inserir(c);
    }

    private void listar() {
        List<Carrinho> lista = dao.listar();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

        System.out.println("\n--- ITENS NO CARRINHO ---");
        System.out.printf("%-5s | %-8s | %-8s | %-5s | %-16s\n", "ID", "CLIENTE", "PRODUTO", "QTD", "DATA ADIÇÃO");
        System.out.println("-------------------------------------------------------------");

        for (Carrinho c : lista) {
            String dataStr = (c.getDataAdicao() != null) ? sdf.format(c.getDataAdicao()) : "N/A";
            System.out.printf("%-5d | %-8d | %-8d | %-5d | %-16s\n",
                    c.getIdCarrinho(),
                    c.getIdCliente(),
                    c.getIdProduto(),
                    c.getQuantidade(),
                    dataStr);
        }
    }

    private void atualizar() {
        listar(); // Mostra a lista para facilitar escolha do ID
        System.out.print("\nDigite o ID do Item do Carrinho para editar: ");
        int id = 0;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
            return;
        }

        Carrinho c = dao.buscarPorId(id);
        if (c == null) {
            System.out.println("Item não encontrado.");
            return;
        }

        System.out.println("\n--- MODO DE EDIÇÃO (Pressione ENTER para manter) ---");

        c.setIdCliente(lerInteiro("ID Cliente", c.getIdCliente()));
        c.setIdProduto(lerInteiro("ID Produto", c.getIdProduto()));
        c.setQuantidade(lerInteiro("Quantidade", c.getQuantidade()));

        dao.atualizar(c);
    }

    private void remover() {
        System.out.print("\nDigite o ID do Item para remover: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            dao.deletar(id);
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
        }
    }

    // === AUXILIAR DE LEITURA (INT) ===
    private int lerInteiro(String label, int valorAtual) {
        System.out.print(label + " [" + valorAtual + "]: ");
        String input = scanner.nextLine();

        if (input.isEmpty()) {
            return valorAtual;
        }

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Valor inválido. Mantendo anterior.");
            return valorAtual;
        }
    }
}