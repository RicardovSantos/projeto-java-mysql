package modelos;

import DadosDAO.PapelDAO;
import entradas.Papel;
import java.util.List;
import java.util.Scanner;

public class PapelEntrada {
    private final PapelDAO dao;
    private final Scanner scanner;

    public PapelEntrada() {
        this.dao = new PapelDAO();
        this.scanner = new Scanner(System.in);
    }

    public void menuPapel() {
        int opcao = 0;
        do {
            System.out.println("\n=== GESTÃO DE PAPÉIS (CARGOS) ===");
            System.out.println("1. Novo Papel");
            System.out.println("2. Listar Papéis");
            System.out.println("3. Atualizar Papel");
            System.out.println("4. Excluir Papel");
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
        System.out.println("\n--- NOVO PAPEL ---");
        Papel p = new Papel();
        System.out.print("Nome do Papel (ex: Gerente): "); p.setNomePapel(scanner.nextLine());
        System.out.print("Descrição: "); p.setDescricao(scanner.nextLine());
        dao.inserirPapel(p);
    }

    private void listar() {
        List<Papel> lista = dao.listarPapeis();
        System.out.println("\n--- LISTA DE PAPÉIS ---");
        for (Papel p : lista) {
            System.out.printf("ID: %d | Nome: %s | Desc: %s\n", p.getIdPapel(), p.getNomePapel(), p.getDescricao());
        }
    }

    private void atualizar() {
        listar();
        System.out.print("ID para editar: ");
        int id = Integer.parseInt(scanner.nextLine());
        Papel p = dao.buscarPorId(id);
        if (p == null) return;

        System.out.println("--- ENTER para manter ---");
        p.setNomePapel(lerTexto("Nome", p.getNomePapel()));
        p.setDescricao(lerTexto("Descrição", p.getDescricao()));
        dao.atualizarPapel(p);
    }

    private void excluir() {
        System.out.print("ID para excluir: ");
        int id = Integer.parseInt(scanner.nextLine());
        dao.deletarPapel(id);
    }

    private String lerTexto(String label, String atual) {
        System.out.print(label + " [" + atual + "]: ");
        String in = scanner.nextLine();
        return in.isEmpty() ? atual : in;
    }
}