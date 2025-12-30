package modelos;

import DadosDAO.ImagemDAO;
import entradas.Imagem;
import java.util.Scanner;

public class ImagemEntrada {
    private final ImagemDAO dao = new ImagemDAO();
    private final Scanner scanner = new Scanner(System.in);

    public void menuImagem() {
        int op = 0;
        do {
            System.out.println("\n=== GALERIA DE IMAGENS ===");
            System.out.println("1. Cadastrar Nova Imagem");
            System.out.println("2. Listar Imagens");
            System.out.println("3. Editar Imagem");
            System.out.println("4. Excluir Imagem");
            System.out.println("0. Voltar");
            try { op = Integer.parseInt(scanner.nextLine()); } catch (Exception e) { op = -1; }

            switch (op) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> editar();
                case 4 -> excluir();
            }
        } while (op != 0);
    }

    private void cadastrar() {
        Imagem img = new Imagem();
        System.out.print("URL da Imagem: "); img.setUrlImagem(scanner.nextLine());
        System.out.print("Descrição Alt: "); img.setDescricaoAlt(scanner.nextLine());
        dao.inserir(img);
    }

    private void listar() {
        for (Imagem img : dao.listar()) {
            System.out.printf("ID: %d | URL: %s | Alt: %s\n",
                    img.getIdImagem(), img.getUrlImagem(), img.getDescricaoAlt());
        }
    }

    private void editar() {
        listar();
        System.out.print("ID para editar: ");
        int id = Integer.parseInt(scanner.nextLine());
        Imagem img = dao.buscarPorId(id);
        if (img == null) return;

        System.out.println("--- ENTER para manter ---");
        img.setUrlImagem(lerTexto("URL", img.getUrlImagem()));
        img.setDescricaoAlt(lerTexto("Descrição Alt", img.getDescricaoAlt()));
        dao.atualizar(img);
    }

    private void excluir() {
        System.out.print("ID para excluir: ");
        dao.deletar(Integer.parseInt(scanner.nextLine()));
    }

    private String lerTexto(String label, String atual) {
        System.out.print(label + " [" + atual + "]: ");
        String in = scanner.nextLine();
        return in.isEmpty() ? atual : in;
    }
}