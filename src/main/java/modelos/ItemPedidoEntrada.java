package modelos;

import DadosDAO.ItemPedidoDAO;
import entradas.ItemPedido;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class ItemPedidoEntrada {
    private final ItemPedidoDAO dao = new ItemPedidoDAO();
    private final Scanner scanner = new Scanner(System.in);

    public void menuItemPedido() {
        int op = 0;
        do {
            System.out.println("\n=== ITENS DO PEDIDO ===");
            System.out.println("1. Adicionar Item ao Pedido");
            System.out.println("2. Listar Itens de um Pedido");
            System.out.println("3. Editar Item");
            System.out.println("4. Remover Item");
            System.out.println("0. Voltar");
            try { op = Integer.parseInt(scanner.nextLine()); } catch (Exception e) { op = -1; }

            switch (op) {
                case 1 -> adicionar();
                case 2 -> listar();
                case 3 -> editar();
                case 4 -> remover();
            }
        } while (op != 0);
    }

    private void adicionar() {
        ItemPedido i = new ItemPedido();
        System.out.print("ID do Pedido: "); i.setIdPedido(Integer.parseInt(scanner.nextLine()));
        System.out.print("ID do Produto: "); i.setIdProduto(Integer.parseInt(scanner.nextLine()));
        System.out.print("Quantidade: "); i.setQuantidade(Integer.parseInt(scanner.nextLine()));
        System.out.print("Preço Unitário (Use ponto .): ");
        i.setPrecoUnitario(new BigDecimal(scanner.nextLine()));
        dao.inserir(i);
    }

    private void listar() {
        System.out.print("Digite o ID do Pedido para ver os itens: ");
        int idPedido = Integer.parseInt(scanner.nextLine());
        List<ItemPedido> lista = dao.listarPorPedido(idPedido);

        System.out.printf("%-5s | %-10s | %-5s | %-10s\n", "ID", "PRODUTO", "QTD", "PREÇO");
        for (ItemPedido i : lista) {
            System.out.printf("%-5d | %-10d | %-5d | R$%s\n",
                    i.getIdItemPedido(), i.getIdProduto(), i.getQuantidade(), i.getPrecoUnitario());
        }
    }

    private void editar() {
        System.out.print("ID do Item (PK) para editar: ");
        int id = Integer.parseInt(scanner.nextLine());
        ItemPedido i = dao.buscarPorId(id);
        if (i == null) { System.out.println("Item não encontrado."); return; }

        System.out.println("--- ENTER para manter ---");
        i.setIdPedido(lerInt("ID Pedido", i.getIdPedido()));
        i.setIdProduto(lerInt("ID Produto", i.getIdProduto()));
        i.setQuantidade(lerInt("Quantidade", i.getQuantidade()));
        i.setPrecoUnitario(lerDecimal("Preço Unit", i.getPrecoUnitario()));

        dao.atualizar(i);
    }

    private void remover() {
        System.out.print("ID do Item para remover: ");
        dao.deletar(Integer.parseInt(scanner.nextLine()));
    }

    // Auxiliares
    private int lerInt(String lbl, int atual) {
        System.out.print(lbl + " [" + atual + "]: ");
        String in = scanner.nextLine();
        return in.isEmpty() ? atual : Integer.parseInt(in);
    }
    private BigDecimal lerDecimal(String lbl, BigDecimal atual) {
        System.out.print(lbl + " [" + atual + "]: ");
        String in = scanner.nextLine();
        return in.isEmpty() ? atual : new BigDecimal(in);
    }
}