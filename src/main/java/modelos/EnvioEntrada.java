package modelos;

import DadosDAO.EnvioDAO;
import entradas.Envio;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class EnvioEntrada {
    private final EnvioDAO dao = new EnvioDAO();
    private final Scanner scanner = new Scanner(System.in);
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public void menuEnvio() {
        int op = 0;
        do {
            System.out.println("\n=== ENVIOS/FRETE ===");
            System.out.println("1. Registrar Envio");
            System.out.println("2. Listar Envios");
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
        Envio e = new Envio();
        System.out.print("ID Pedido: "); e.setIdPedido(Integer.parseInt(scanner.nextLine()));
        System.out.print("Método (Correios/Sedex): "); e.setMetodoEnvio(scanner.nextLine());
        System.out.print("Rastreio: "); e.setCodigoRastreio(scanner.nextLine());
        System.out.print("Custo Frete: "); e.setCustoFrete(new BigDecimal(scanner.nextLine()));
        System.out.print("Previsão (dd/MM/yyyy): ");
        try { e.setPrevisaoEntrega(LocalDate.parse(scanner.nextLine(), fmt)); } catch(Exception x) {}
        dao.inserir(e);
    }

    private void listar() {
        for (Envio e : dao.listar()) {
            System.out.printf("ID: %d | Rastreio: %s | Frete: R$%s | Previsão: %s\n",
                    e.getIdEnvio(), e.getCodigoRastreio(), e.getCustoFrete(),
                    (e.getPrevisaoEntrega() != null ? e.getPrevisaoEntrega().format(fmt) : "N/A"));
        }
    }

    private void atualizar() {
        System.out.print("ID Envio: ");
        int id = Integer.parseInt(scanner.nextLine());
        Envio e = dao.buscarPorId(id);
        if (e == null) return;

        System.out.println("--- ENTER para manter ---");
        e.setMetodoEnvio(lerString("Método", e.getMetodoEnvio()));
        e.setCodigoRastreio(lerString("Rastreio", e.getCodigoRastreio()));
        e.setCustoFrete(lerDecimal("Frete", e.getCustoFrete()));
        e.setPrevisaoEntrega(lerData("Previsão", e.getPrevisaoEntrega()));

        dao.atualizar(e);
    }

    private String lerString(String l, String a) {
        System.out.print(l + " [" + a + "]: "); String s = scanner.nextLine(); return s.isEmpty() ? a : s;
    }
    private BigDecimal lerDecimal(String l, BigDecimal a) {
        System.out.print(l + " [" + a + "]: "); String s = scanner.nextLine(); return s.isEmpty() ? a : new BigDecimal(s);
    }
    private LocalDate lerData(String l, LocalDate a) {
        String dataStr = (a != null) ? a.format(fmt) : "";
        System.out.print(l + " [" + dataStr + "]: ");
        String s = scanner.nextLine();
        if (s.isEmpty()) return a;
        try { return LocalDate.parse(s, fmt); } catch (Exception x) { return a; }
    }
}