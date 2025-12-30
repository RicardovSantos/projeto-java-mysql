package modelos;

import DadosDAO.ProdutoDAO;
import entradas.Produto;
import java.math.BigDecimal;
import java.util.Scanner;
import java.util.List;
public class ProdutoEntrada {

    private final ProdutoDAO produtoDAO;
    private final Scanner scanner;

    public ProdutoEntrada() {
        this.produtoDAO = new ProdutoDAO();
        this.scanner = new Scanner(System.in);
    }

    // === MENU DE PRODUTOS ===
    public void menuProduto() {
        int opcao = 0;
        do {
            System.out.println("\n=== GESTÃO DE PRODUTOS ===");
            System.out.println("1. Cadastrar Novo");
            System.out.println("2. Listar Todos");
            System.out.println("3. Atualizar Produto");
            System.out.println("4. Excluir Produto");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) { opcao = -1; }

            switch (opcao) {
                case 1 -> cadastrarProdutoConsole();
                case 2 -> listarProdutosConsole();
                case 3 -> atualizarProdutoConsole();
                case 4 -> excluirProdutoConsole();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    // Método CREATE (O que você já tinha, ajustado para ser privado)
    private void cadastrarProdutoConsole() {
        Produto p = capturarDadosProduto(new Produto()); // Reutilizei a lógica de input
        produtoDAO.inserirProduto(p);
    }

    // Método READ
    private void listarProdutosConsole() {
        List<Produto> lista = produtoDAO.listarProdutos();
        System.out.println("\n--- LISTA DE PRODUTOS ---");
        System.out.printf("%-5s | %-20s | %-10s | %-10s\n", "ID", "NOME", "PREÇO", "ESTOQUE");
        System.out.println("---------------------------------------------------------");
        for (Produto p : lista) {
            System.out.printf("%-5d | %-20s | R$%-8s | %-10d\n",
                    p.getIdProduto(),
                    p.getNomeProduto(),
                    p.getPreco(),
                    p.getEstoque());
        }
    }

    private void atualizarProdutoConsole() {
        listarProdutosConsole();
        System.out.print("\nDigite o ID do produto para editar: ");
        int id = Integer.parseInt(scanner.nextLine());

        // 1. Busca os dados atuais do banco
        Produto p = produtoDAO.buscarPorId(id);

        if (p == null) {
            System.out.println("❌ Produto não encontrado!");
            return;
        }

        System.out.println("\n--- MODO DE EDIÇÃO (Pressione ENTER para manter o valor atual) ---");

        // 2. Usa os métodos auxiliares para editar campo a campo

        String novoNome = lerTexto("Nome", p.getNomeProduto());
        p.setNomeProduto(novoNome);

        String novaDesc = lerTexto("Descrição", p.getDescricao());
        p.setDescricao(novaDesc);

        String novoSku = lerTexto("SKU", p.getSku());
        p.setSku(novoSku);

        BigDecimal novoPreco = lerDecimal("Preço Venda", p.getPreco());
        p.setPreco(novoPreco);

        BigDecimal novoCusto = lerDecimal("Preço Custo", p.getPrecoCusto());
        p.setPrecoCusto(novoCusto);

        int novoEstoque = lerInteiro("Estoque", p.getEstoque());
        p.setEstoque(novoEstoque);

        // Ativo é boolean, fazemos uma lógica simples
        System.out.print("Ativo [" + (p.isAtivo() ? "S" : "N") + "]: ");
        String ativoStr = scanner.nextLine();
        if (!ativoStr.isEmpty()) {
            p.setAtivo(ativoStr.equalsIgnoreCase("S"));
        }

        // Relacionamentos (IDs)
        p.setIdCategoria(lerInteiro("ID Categoria", p.getIdCategoria()));
        p.setIdMarca(lerInteiro("ID Marca", p.getIdMarca()));
        p.setIdFornecedor(lerInteiro("ID Fornecedor", p.getIdFornecedor()));

        // 3. Salva no banco
        produtoDAO.atualizarProduto(p);
    }

    // ========================================================
    // MÉTODOS AUXILIARES (A MÁGICA ACONTECE AQUI)
    // ========================================================

    // Para Strings (Nome, SKU, etc)
    private String lerTexto(String campo, String valorAtual) {
        System.out.print(campo + " [" + valorAtual + "]: ");
        String entrada = scanner.nextLine();
        // Se estiver vazio, retorna o valor antigo. Senão, retorna o novo.
        return entrada.isEmpty() ? valorAtual : entrada;
    }

    // Para Inteiros (Estoque, IDs)
    private int lerInteiro(String campo, int valorAtual) {
        System.out.print(campo + " [" + valorAtual + "]: ");
        String entrada = scanner.nextLine();
        if (entrada.isEmpty()) {
            return valorAtual;
        }
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Número inválido. Mantendo valor anterior.");
            return valorAtual;
        }
    }

    // Para BigDecimal (Preços)
    private BigDecimal lerDecimal(String campo, BigDecimal valorAtual) {
        System.out.print(campo + " [" + valorAtual + "]: ");
        String entrada = scanner.nextLine();
        if (entrada.isEmpty()) {
            return valorAtual;
        }
        try {
            return new BigDecimal(entrada.replace(",", "."));
        } catch (Exception e) {
            System.out.println("⚠️ Valor inválido. Mantendo valor anterior.");
            return valorAtual;
        }
    }

    // Método DELETE
    private void excluirProdutoConsole() {
        System.out.print("\nDigite o ID do produto para EXCLUIR: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Tem certeza? Isso apaga permanentemente (S/N): ");
        if (scanner.nextLine().equalsIgnoreCase("S")) {
            produtoDAO.deletarProduto(id);
        }
    }

    // MÉTODO AUXILIAR (Para não repetir código de digitação no Cadastrar e Atualizar)
    private Produto capturarDadosProduto(Produto p) {
        System.out.print("Nome: "); p.setNomeProduto(scanner.nextLine());
        System.out.print("Descrição: "); p.setDescricao(scanner.nextLine());
        System.out.print("SKU: "); p.setSku(scanner.nextLine());

        System.out.print("Preço Venda: ");
        p.setPreco(new BigDecimal(scanner.nextLine().replace(",", ".")));

        System.out.print("Preço Custo: ");
        p.setPrecoCusto(new BigDecimal(scanner.nextLine().replace(",", ".")));

        System.out.print("Ativo (S/N): ");
        p.setAtivo(scanner.nextLine().equalsIgnoreCase("S"));

        System.out.print("Estoque: ");
        p.setEstoque(Integer.parseInt(scanner.nextLine()));

        System.out.println("-- IDs Relacionados --");
        System.out.print("ID Categoria: "); p.setIdCategoria(Integer.parseInt(scanner.nextLine()));
        System.out.print("ID Marca: "); p.setIdMarca(Integer.parseInt(scanner.nextLine()));
        System.out.print("ID Fornecedor: "); p.setIdFornecedor(Integer.parseInt(scanner.nextLine()));

        return p;
    }
}


