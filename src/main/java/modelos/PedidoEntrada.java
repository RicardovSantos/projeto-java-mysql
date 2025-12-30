package modelos;

import DadosDAO.PedidoDAO;
import entradas.Pedido;
import java.math.BigDecimal;
import java.util.Scanner;

public class PedidoEntrada {
    private final PedidoDAO dao = new PedidoDAO();
    private final Scanner scanner = new Scanner(System.in);

    public void menuPedido() {
        int op = 0;
        do {
            System.out.println("\n=== GESTÃO DE PEDIDOS ===");
            System.out.println("1. Novo Pedido");
            System.out.println("2. Listar Pedidos");
            System.out.println("3. Atualizar Status/Dados");
            System.out.println("0. Voltar");
            try { op = Integer.parseInt(scanner.nextLine()); } catch(Exception e) { op = -1; }

            switch (op) {
                case 1 -> novo();
                case 2 -> listar();
                case 3 -> atualizar();
            }
        } while (op != 0);
    }

    private void novo() {
        Pedido p = new Pedido();
        System.out.print("ID Cliente: "); p.setIdCliente(Integer.parseInt(scanner.nextLine()));
        System.out.print("ID Endereço: "); p.setIdEndereco(Integer.parseInt(scanner.nextLine()));
        p.setValorTotal(BigDecimal.ZERO); // Valor começa zerado, soma depois com os itens
        dao.inserir(p);
    }

    private void listar() {
        System.out.printf("%-5s | %-10s | %-15s | %-10s\n", "ID", "CLIENTE", "STATUS", "TOTAL");
        for (Pedido p : dao.listar()) {
            System.out.printf("%-5d | %-10d | %-15s | R$%s\n",
                    p.getIdPedido(), p.getIdCliente(), p.getStatusPedido(), p.getValorTotal());
        }
    }

    private void atualizar() {
        listar();
        System.out.print("ID Pedido: "); int id = Integer.parseInt(scanner.nextLine());
        Pedido p = dao.buscarPorId(id);
        if (p == null) return;

        System.out.println("--- ENTER para manter ---");
        p.setIdCliente(lerInt("ID Cliente", p.getIdCliente()));
        p.setIdEndereco(lerInt("ID Endereço", p.getIdEndereco()));
        p.setStatusPedido(lerString("Status", p.getStatusPedido()));

        dao.atualizar(p);
    }

    private String lerString(String label, String atual) {
        System.out.print(label + " [" + atual + "]: ");
        String in = scanner.nextLine();
        return in.isEmpty() ? atual : in;
    }

    private int lerInt(String label, int atual) {
        System.out.print(label + " [" + atual + "]: ");
        String in = scanner.nextLine();
        return in.isEmpty() ? atual : Integer.parseInt(in);
    }
}