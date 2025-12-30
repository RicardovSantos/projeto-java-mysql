package modelos;

import DadosDAO.ImagemProdutoDAO;
import entradas.ImagemProduto;
import java.util.Scanner;

public class ImagemProdutoEntrada {
    private final ImagemProdutoDAO dao = new ImagemProdutoDAO();
    private final Scanner scanner = new Scanner(System.in);

    public void menuImagemProduto() {
        int op = 0;
        do {
            System.out.println("\n=== VINCULAR IMAGENS A PRODUTOS ===");
            System.out.println("1. Vincular Nova");
            System.out.println("2. Listar Vínculos");
            System.out.println("3. Editar Vínculo");
            System.out.println("4. Remover Vínculo");
            System.out.println("0. Voltar");
            try { op = Integer.parseInt(scanner.nextLine()); } catch (Exception e) { op = -1; }

            switch (op) {
                case 1 -> vincular();
                case 2 -> listar();
                case 3 -> editar();
                case 4 -> remover();
            }
        } while (op != 0);
    }

    private void vincular() {
        ImagemProduto ip = new ImagemProduto();
        System.out.print("ID Produto: "); ip.setIdProduto(Integer.parseInt(scanner.nextLine()));
        System.out.print("ID Imagem (Galeria): "); ip.setIdImagem(Integer.parseInt(scanner.nextLine()));
        System.out.print("Ordem de Exibição (1, 2...): "); ip.setOrdem(Integer.parseInt(scanner.nextLine()));
        dao.inserir(ip);
    }

    private void listar() {
        System.out.printf("%-5s | %-10s | %-10s | %-5s\n", "ID", "PRODUTO", "IMAGEM", "ORD");
        for (ImagemProduto ip : dao.listar()) {
            System.out.printf("%-5d | %-10d | %-10d | %-5d\n",
                    ip.getIdImagemProduto(), ip.getIdProduto(), ip.getIdImagem(), ip.getOrdem());
        }
    }

    private void editar() {
        listar();
        System.out.print("ID do Vínculo (PK) para editar: ");
        int id = Integer.parseInt(scanner.nextLine());
        ImagemProduto ip = dao.buscarPorId(id);
        if (ip == null) return;

        System.out.println("--- ENTER para manter ---");
        ip.setIdProduto(lerInteiro("ID Produto", ip.getIdProduto()));
        ip.setIdImagem(lerInteiro("ID Imagem", ip.getIdImagem()));
        ip.setOrdem(lerInteiro("Ordem", ip.getOrdem()));
        dao.atualizar(ip);
    }

    private void remover() {
        System.out.print("ID do Vínculo para remover: ");
        dao.deletar(Integer.parseInt(scanner.nextLine()));
    }

    private int lerInteiro(String label, int atual) {
        System.out.print(label + " [" + atual + "]: ");
        String in = scanner.nextLine();
        if (in.isEmpty()) return atual;
        try { return Integer.parseInt(in); } catch (Exception e) { return atual; }
    }
}