package modelos;

import DadosDAO.PagamentoDAO;
import entradas.Pagamento;
import java.math.BigDecimal;
import java.util.Scanner;

public class PagamentoEntrada {
    private final PagamentoDAO dao = new PagamentoDAO();
    private final Scanner scanner = new Scanner(System.in);

    public void menuPagamento() {
        int op = 0;
        do {
            System.out.println("\n=== PAGAMENTOS ===");
            System.out.println("1. Registrar Pagamento");
            System.out.println("2. Listar Todos");
            System.out.println("3. Atualizar Dados");
            System.out.println("0. Voltar");
            try { op = Integer.parseInt(scanner.nextLine()); } catch (Exception e) { op = -1; }

            switch (op) {
                case 1 -> registrar();
                case 2 -> listar();
                case 3 -> atualizar();
            }
        } while (op != 0);
    }

    private void registrar() {
        Pagamento p = new Pagamento();
        System.out.print("ID Pedido: "); p.setIdPedido(Integer.parseInt(scanner.nextLine()));
        System.out.print("Valor: "); p.setValorPagamento(new BigDecimal(scanner.nextLine()));
        System.out.print("Método (Pix, Cartão): "); p.setMetodoPagamento(scanner.nextLine());
        System.out.print("Status (Aprovado, Pendente): "); p.setStatusPagamento(scanner.nextLine());
        System.out.print("ID Transação (Gateway): "); p.setTransacaoGatewayId(scanner.nextLine());
        dao.inserir(p);
    }

    private void listar() {
        for (Pagamento p : dao.listar()) {
            System.out.printf("ID: %d | Pedido: %d | Val: R$%s | Status: %s\n",
                    p.getIdPagamento(), p.getIdPedido(), p.getValorPagamento(), p.getStatusPagamento());
        }
    }

    private void atualizar() {
        System.out.print("ID Pagamento para editar: ");
        int id = Integer.parseInt(scanner.nextLine());
        Pagamento p = dao.buscarPorId(id);
        if (p == null) return;

        System.out.println("--- ENTER para manter ---");
        p.setValorPagamento(lerDecimal("Valor", p.getValorPagamento()));
        p.setMetodoPagamento(lerString("Método", p.getMetodoPagamento()));
        p.setStatusPagamento(lerString("Status", p.getStatusPagamento()));
        p.setTransacaoGatewayId(lerString("ID Gateway", p.getTransacaoGatewayId()));
        dao.atualizar(p);
    }

    private String lerString(String l, String a) {
        System.out.print(l + " [" + a + "]: "); String s = scanner.nextLine(); return s.isEmpty() ? a : s;
    }
    private BigDecimal lerDecimal(String l, BigDecimal a) {
        System.out.print(l + " [" + a + "]: "); String s = scanner.nextLine(); return s.isEmpty() ? a : new BigDecimal(s);
    }
}