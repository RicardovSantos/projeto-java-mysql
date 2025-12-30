package modelos;

import DadosDAO.FuncionarioDAO;
import entradas.Funcionario;
import java.util.List;
import java.util.Scanner;

public class FuncionarioEntrada {
    private final FuncionarioDAO dao;
    private final Scanner scanner;

    public FuncionarioEntrada() {
        this.dao = new FuncionarioDAO();
        this.scanner = new Scanner(System.in);
    }

    public void menuFuncionario() {
        int opcao = 0;
        do {
            System.out.println("\n=== GESTÃO DE FUNCIONÁRIOS ===");
            System.out.println("1. Novo Funcionário");
            System.out.println("2. Listar Funcionários");
            System.out.println("3. Atualizar Funcionário");
            System.out.println("4. Excluir Funcionário");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            try { opcao = Integer.parseInt(scanner.nextLine()); } catch (Exception e) { opcao = -1; }

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> atualizar();
                case 4 -> excluir();
                case 0 -> System.out.println("Voltando...");
            }
        } while (opcao != 0);
    }

    private void cadastrar() {
        System.out.println("\n--- NOVO FUNCIONÁRIO ---");
        Funcionario f = new Funcionario();

        System.out.print("ID do Papel (Cargo): ");
        f.setIdPapel(Integer.parseInt(scanner.nextLine()));

        System.out.print("Nome: "); f.setNome(scanner.nextLine());
        System.out.print("Email: "); f.setEmail(scanner.nextLine());
        System.out.print("Senha: "); f.setSenha(scanner.nextLine());
        System.out.print("Telefone: "); f.setTelFuncionario(scanner.nextLine());

        System.out.print("Ativo (S/N): ");
        f.setAtivo(scanner.nextLine().equalsIgnoreCase("S"));

        dao.inserirFuncionario(f);
    }

    private void listar() {
        List<Funcionario> lista = dao.listarFuncionarios();
        System.out.println("\n--- LISTA ---");
        System.out.printf("%-5s | %-20s | %-10s | %-5s\n", "ID", "NOME", "ID PAPEL", "ATIVO");
        for (Funcionario f : lista) {
            System.out.printf("%-5d | %-20s | %-10d | %-5s\n",
                    f.getIdFuncionario(), f.getNome(), f.getIdPapel(), (f.isAtivo() ? "Sim" : "Não"));
        }
    }

    private void atualizar() {
        listar();
        System.out.print("ID para editar: ");
        int id = Integer.parseInt(scanner.nextLine());
        Funcionario f = dao.buscarPorId(id);
        if (f == null) return;

        System.out.println("--- ENTER para manter ---");

        f.setIdPapel(lerInteiro("ID Papel", f.getIdPapel()));
        f.setNome(lerTexto("Nome", f.getNome()));
        f.setEmail(lerTexto("Email", f.getEmail()));
        f.setSenha(lerTexto("Senha", f.getSenha())); // Considere não mostrar a senha antiga
        f.setTelFuncionario(lerTexto("Telefone", f.getTelFuncionario()));

        // Lógica especial para Boolean com Enter
        System.out.print("Ativo [" + (f.isAtivo() ? "S" : "N") + "]: ");
        String ativoStr = scanner.nextLine();
        if (!ativoStr.isEmpty()) {
            f.setAtivo(ativoStr.equalsIgnoreCase("S"));
        }

        dao.atualizarFuncionario(f);
    }

    private void excluir() {
        System.out.print("ID para excluir: ");
        int id = Integer.parseInt(scanner.nextLine());
        dao.deletarFuncionario(id);
    }

    // Auxiliares
    private String lerTexto(String label, String atual) {
        System.out.print(label + " [" + atual + "]: ");
        String in = scanner.nextLine();
        return in.isEmpty() ? atual : in;
    }

    private int lerInteiro(String label, int atual) {
        System.out.print(label + " [" + atual + "]: ");
        String in = scanner.nextLine();
        if (in.isEmpty()) return atual;
        try { return Integer.parseInt(in); } catch (Exception e) { return atual; }
    }
}