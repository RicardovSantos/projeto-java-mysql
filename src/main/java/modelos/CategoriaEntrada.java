package modelos;

import DadosDAO.CategoriaDAO;
import entradas.Categoria;
import java.util.Scanner;

public class CategoriaEntrada {
    private final CategoriaDAO dao = new CategoriaDAO();
    private final Scanner scanner = new Scanner(System.in);

    public void menuCategoria() {
        int op = 0;
        do {
            System.out.println("\n=== CATEGORIAS ===");
            System.out.println("1. Nova | 2. Listar | 3. Editar | 4. Excluir | 0. Sair");
            op = Integer.parseInt(scanner.nextLine());
            switch (op) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> editar();
                case 4 -> excluir();
            }
        } while (op != 0);
    }

    private void cadastrar() {
        Categoria c = new Categoria();
        System.out.print("Nome: "); c.setNomeCategoria(scanner.nextLine());
        System.out.print("Descrição: "); c.setDescricao(scanner.nextLine());
        dao.inserir(c);
    }

    private void listar() {
        for (Categoria c : dao.listar()) {
            System.out.println(c.getIdCategoria() + " - " + c.getNomeCategoria());
        }
    }

    private void editar() {
        listar();
        System.out.print("ID: "); int id = Integer.parseInt(scanner.nextLine());
        Categoria c = dao.buscarPorId(id);
        if (c != null) {
            System.out.println("ENTER para manter atual:");
            c.setNomeCategoria(ler("Nome", c.getNomeCategoria()));
            c.setDescricao(ler("Desc", c.getDescricao()));
            dao.atualizar(c);
        }
    }

    private void excluir() {
        System.out.print("ID: "); dao.deletar(Integer.parseInt(scanner.nextLine()));
    }

    private String ler(String label, String atual) {
        System.out.print(label + " [" + atual + "]: ");
        String in = scanner.nextLine();
        return in.isEmpty() ? atual : in;
    }
}