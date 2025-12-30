import entradas.Categoria;
import entradas.ItemPedido;
import entradas.Papel;
import modelos.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Instanciar dentro do main1
        ProdutoEntrada produtoEntrada = new ProdutoEntrada();
        ClienteEntrada clienteEntrada = new ClienteEntrada();
        EnderecoEntrada enderecoEntrada = new EnderecoEntrada();
        FornecedorEntrada fornecedorEntrada = new FornecedorEntrada();
        PapelEntrada papelEntrada = new PapelEntrada();
        FuncionarioEntrada funcionarioEntrada = new FuncionarioEntrada();
        MarcaEntrada marcaEntrada = new MarcaEntrada();
        PedidoEntrada pedidoEntrada = new PedidoEntrada();
        CarrinhoEntrada carrinhoEntrada = new CarrinhoEntrada();
        PagamentoEntrada pagamentoEntrada = new PagamentoEntrada();
        ItemPedidoEntrada itemPedidoEntrada = new ItemPedidoEntrada();
        ImagemProdutoEntrada imagemProdutoEntrada = new ImagemProdutoEntrada();
        ImagemEntrada imagemEntrada = new ImagemEntrada();
        EnvioEntrada envioEntrada = new EnvioEntrada();
        CategoriaEntrada categoriaEntrada = new CategoriaEntrada();

        Scanner entrada = new Scanner(System.in);
        int opcao = 0;

        do {
            System.out.println(" =============== Eletro Santos ============== ");
            System.out.println("\n -- Digite uma das opções do Menu Principal: --");
            System.out.println("  [1]  Produtos");
            System.out.println("  [2]  Clientes ");
            System.out.println("  [3]  Endereço ");
            System.out.println("  [4]  Fornecedor ");
            System.out.println("  [5]  Papel ");
            System.out.println("  [6]  Funcionário ");
            System.out.println("  [7]  Marca ");
            System.out.println("  [8]  Pedido ");
            System.out.println("  [9]  Carrinho ");
            System.out.println("  [10]  Pagamentos ");
            System.out.println("  [11]  Itens do Pedido ");
            System.out.println("  [12]  Imagens do Produto ");
            System.out.println("  [13]  Imagem URL");
            System.out.println("  [13]  Envios ");
            System.out.println("  [13]  Categorias ");
            System.out.println("  [0] Sair");
            System.out.print("Opção: ");

            // Tratamento simples para evitar erro se digitar letra
            if(entrada.hasNextInt()) {
                opcao = entrada.nextInt();
                entrada.nextLine(); // Limpar buffer do teclado
            } else {
                entrada.next(); // Descarta entrada inválida
                opcao = -1;
            }

            switch (opcao) {
                // CORREÇÃO 3: Chamada do método correta
                case 1 -> produtoEntrada.menuProduto();
                case 2 -> clienteEntrada.menuCliente();
                case 3 -> enderecoEntrada.menuEndereco();
                case 4 -> fornecedorEntrada.menuFornecedor();
                case 5 -> papelEntrada.menuPapel();
                case 6 -> funcionarioEntrada.menuFuncionario();
                case 7 -> marcaEntrada.menuMarca();
                case 8 -> pedidoEntrada.menuPedido();
                case 9 -> carrinhoEntrada.menuCarrinho();
                case 10 -> pagamentoEntrada.menuPagamento();
                case 11 -> itemPedidoEntrada.menuItemPedido();
                case 12 -> imagemProdutoEntrada.menuImagemProduto();
                case 13 -> imagemEntrada.menuImagem();
                case 14 -> envioEntrada.menuEnvio();
                case 15 -> categoriaEntrada.menuCategoria();
                case 0 -> System.out.println("- - - - Encerrando - - - -");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        entrada.close();
        System.out.println("Finalizado");
    }
}