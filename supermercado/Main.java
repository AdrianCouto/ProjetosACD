import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Produto> produtosDisponiveis = new ArrayList<>();
        produtosDisponiveis.add(new Produto(Descricao.ARROZ, 5.50, 50));
        produtosDisponiveis.add(new Produto(Descricao.FEIJAO, 7.80, 40));
        produtosDisponiveis.add(new Produto(Descricao.FARINHA, 4.20, 30));
        produtosDisponiveis.add(new Produto(Descricao.LEITE, 4.90, 60));

        Pedido novoPedido = null;
        int opc = 3;

        while (opc != 0) {

            System.out.println("\nMENU:\n1 - Novo pedido\n2 - Realizar pagamento\n0 - Sair");
            System.out.print("Escolha: ");

            opc = scanner.nextInt();
            scanner.nextLine();

            switch (opc) {

                case 1:
                    System.out.println("\nNOVO PEDIDO");
                    System.out.print("Digite o nome do cliente: ");
                    String nome = scanner.nextLine();

                    System.out.print("Digite o CPF do cliente: ");
                    String cpf = scanner.nextLine();

                    Cliente cliente = new Cliente(nome, cpf);
                    novoPedido = new Pedido(cliente);

                    int adcproduto = 1;

                    while (adcproduto != 0) {

                        System.out.println("\nPRODUTOS DISPONÍVEIS");
                        for (int i = 0; i < produtosDisponiveis.size(); i++) {
                            Produto prod = produtosDisponiveis.get(i);
                            System.out.printf("- %s (valor: R$ %.2f | estoque: %d)\n",
                                prod.getDescricao(), prod.getPreco(), prod.getQtdEstoque());
                        }

                        System.out.print("\nDigite o produto escolhido: ");
                        String escolha = scanner.nextLine().toUpperCase();

                        Produto produtoSelecionado = null;
                        for (Produto prod: produtosDisponiveis) {
                            if (prod.getDescricao().name().equals(escolha)) {
                                produtoSelecionado = prod;
                                break;
                            }
                        }

                        if (produtoSelecionado == null) {
                            System.out.println("Produto não encontrado!");
                        } else {
                            System.out.print("Digite a quantidade desejada: ");
                            int qtd = scanner.nextInt();
                            scanner.nextLine();

                            if (qtd <= 0) {
                                System.out.println("A quantidade deve ser maior que zero!");
                            } else if (qtd > produtoSelecionado.getQtdEstoque()) {
                                System.out.printf("Produto sem estoque suficiente! (estoque atual: %d)\n",
                                    produtoSelecionado.getQtdEstoque());
                            } else {
                                Item item = new Item(produtoSelecionado, qtd);
                                novoPedido.adicionarItem(item);

                                produtoSelecionado.darBaixaEstoque(qtd);

                                System.out.println("Produto adicionado ao pedido!");
                            }
                        }

                        System.out.print("\nDeseja adicionar mais um produto? (1 - Sim / 0 - Não): ");
                        adcproduto = scanner.nextInt();
                        scanner.nextLine();
                    }
                    break;

                case 2:
                    System.out.println("\nREALIZAR PAGAMENTO");

                    if (novoPedido == null || novoPedido.getItens().isEmpty()) {
                        System.out.println("Nenhum pedido em aberto!");
                    } else {
                        System.out.println("Cliente: " + novoPedido.getCliente().getNome());
                        System.out.printf("Total do Pedido: R$ %.2f\n", novoPedido.calcularTotal());

                        System.out.println("\nFormas de pagamento disponíveis:");
                        for (TipoPagamento tp : TipoPagamento.values()) {
                            System.out.println("- " + tp);
                        }

                        System.out.print("Digite a forma de pagamento: ");
                        String forma = scanner.nextLine().toUpperCase();


                        TipoPagamento pagamento = TipoPagamento.valueOf(forma);
                        novoPedido.setPagamento(pagamento);

                    }
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        scanner.close();
    }
}
