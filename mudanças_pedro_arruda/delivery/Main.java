import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;

// Esse arquivo é apenas para testes.

public class Main {

    // ja coemca gravando tudo na pasta dados
    static void salvar(ArrayList<Entidade> usuarios, Cardapio cardapio, FilaPedidos fila) {
        try {
            GerenciadorArquivos.salvarTudo(usuarios, cardapio, fila);
        } catch (PersistenciaException e) {
            System.out.println("Erro ao salvar os arquivos: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        // Objetos para os testes

        Cardapio cardapio = new Cardapio();
        FilaPedidos fila = new FilaPedidos();

        Cliente ana = new Cliente(1, "Ana", "123", "ana@email.com");
        Cliente bruno = new Cliente(2, "Bruno", "456", "bruno@email.com");
        Restaurante rest = new Restaurante(100, "Face Burger", "789", "restaurante@email.com");

        ArrayList<Entidade> cadastroUsuarios = new ArrayList<>();

        // carrega os arquivos gravados (usuarios, cardapio e pedidos)
        try {
            cadastroUsuarios = GerenciadorArquivos.carregarUsuarios();
            GerenciadorArquivos.carregarCardapio(cardapio);
            GerenciadorArquivos.carregarPedidos(fila, cadastroUsuarios);
        } catch (PersistenciaException e) {
            System.out.println("Erro ao carregar os arquivos: " + e.getMessage());
        }

        // cria usuarios inicis na 1 execução: 2 cientes 1 restaurante
        if (cadastroUsuarios.isEmpty()) {
            cadastroUsuarios.add(bruno);
            cadastroUsuarios.add(ana);
            cadastroUsuarios.add(rest);

            // cardapio inical se tiver vazio
            if (cardapio.getProdutos().isEmpty()) {
                try {
                    rest.cadastrarProduto(cardapio, "X-Burger", new BigDecimal("25.50"), true);
                    rest.cadastrarProduto(cardapio, "Refrigerante", new BigDecimal("6.00"), true);
                    rest.cadastrarProduto(cardapio, "Batata", new BigDecimal("12.00"), true);
                    rest.cadastrarProduto(cardapio, "Pizza", new BigDecimal("45.00"), true);
                    rest.cadastrarProduto(cardapio, "Sorvete", new BigDecimal("9.50"), false);
                } catch (ProdutoException e) {
                    System.out.println("Erro ao criar o cardápio inicial: " + e.getMessage());
                }
            }

            salvar(cadastroUsuarios, cardapio, fila);
        }

        SistemaAutenticacao autenticacao = new SistemaAutenticacao(cadastroUsuarios);

        Scanner sc = new Scanner(System.in);

        boolean sistemaLigado = true;

        while (sistemaLigado) {

            System.out.println("\n");
            System.out.println("+----------------------------------------------------------+");
            System.out.println("| CADASTRAR: 1       |       LOGIN: 2       |    SAIR: 3    |");
            System.out.println("+----------------------------------------------------------+");

            int x = sc.nextInt();

            if (x == 1) {
                autenticacao.cadastrar_cliente();
                salvar(cadastroUsuarios, cardapio, fila);

            } else if (x == 2) {
                Entidade usuario = autenticacao.usuario_login();

                if (usuario instanceof Cliente) {
                    Cliente clienteLogado = (Cliente) usuario;

                    System.out.println("Bem-vindo, " + clienteLogado.getNome());

                    int opcao = 0;

                    while (opcao != 9) {

                        System.out.println("\n");
                        System.out.println("+----------------------------------------------------------+");
                        System.out.println("|                      MENU DO CLIENTE                     |");
                        System.out.println("|                  " + clienteLogado.getNome() + "                         |");
                        System.out.println("+----------------------------------------------------------+");
                        System.out.println("| CONSULTAR CARDÁPIO: 1    | ADICIONAR AO CARRINHO: 2      |");
                        System.out.println("| REMOVER DO CARRINHO: 3   | VISUALIZAR CARRINHO: 4        |");
                        System.out.println("| FAZER PEDIDO: 5          | VISUALIZAR MEUS PEDIDOS: 6    |");
                        System.out.println("| ENCERRAR SESSÃO: 9       |                               |");
                        System.out.println("+----------------------------------------------------------+");

                        opcao = sc.nextInt();

                        switch (opcao) {

                            case 1:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("|                 CONSULTANDO CARDÁPIO                     |");
                                System.out.println("+----------------------------------------------------------+");

                                clienteLogado.consultarCardapio(cardapio);
                                break;

                            case 2:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("|               ADICIONANDO AO CARRINHO                    |");
                                System.out.println("+----------------------------------------------------------+");

                                System.out.println("Nome do produto que deseja adicionar ao carrinho:");
                                sc.nextLine();
                                String nomeAdicionar = sc.nextLine();

                                try {
                                    clienteLogado.adicionarAoCarrinho(cardapio, nomeAdicionar);
                                } catch (CarrinhoException e) {
                                    System.out.println("Erro: " + e.getMessage());
                                }

                                break;

                            case 3:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("|                REMOVENDO DO CARRINHO                     |");
                                System.out.println("+----------------------------------------------------------+");

                                System.out.println("Nome do produto que deseja remover do carrinho:");
                                sc.nextLine();
                                String nomeRemover = sc.nextLine();

                                try {
                                    clienteLogado.removerDoCarrinho(nomeRemover);
                                } catch (CarrinhoException e) {
                                    System.out.println("Erro: " + e.getMessage());
                                }

                                break;

                            case 4:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("|                 VISUALIZANDO CARRINHO                    |");
                                System.out.println("+----------------------------------------------------------+");

                                clienteLogado.verCarrinho();
                                break;

                            case 5:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("|                    FAZENDO PEDIDO                        |");
                                System.out.println("+----------------------------------------------------------+");

                                System.out.println(
                                    "Escolha o tipo de entrega:\n" +
                                    "Entrega normal (frete grátis, entrega em até 1h): 1\n" +
                                    "Entrega Turbo (frete pode variar, entrega em até 20 minutos): 2"
                                );

                                int tipoEntrega = sc.nextInt();

                                Entrega entregaAtual = null;

                                if (tipoEntrega == 1) {
                                    entregaAtual = new EntregaComum();

                                } else if (tipoEntrega == 2) {
                                    entregaAtual = new EntregaTurbo();

                                } else {
                                    System.out.println("Tipo de entrega inválido.");
                                    break;
                                }

                                System.out.println("Escolha a forma de pagamento:\n Pix:1 \n Cartão:2");
                                int tipoPagamento = sc.nextInt();

                                Pagamento pagamentoAtual = null;

                                try {
                                    if (tipoPagamento == 1) {
                                        pagamentoAtual = new Pix();

                                    } else if (tipoPagamento == 2) {
                                        System.out.println("Escolha o número de parcelas até 3 parcelas : 1 2 3");
                                        int parcelas = sc.nextInt();
                                        pagamentoAtual = new Cartao(parcelas);

                                    } else {
                                        System.out.println("Forma de pagamento inválida.");
                                        break;
                                    }

                                    Pedido pedido = clienteLogado.fazerPedido(
                                        entregaAtual,
                                        pagamentoAtual,
                                        fila
                                    );

                                    System.out.println("Pedido realizado com sucesso!");
                                    pedido.exibir();

                                } catch (CarrinhoException | PagamentoException e) {
                                    System.out.println("Erro: " + e.getMessage());
                                }

                                break;

                            case 6:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("|             VISUALIZANDO LISTA DE PEDIDOS                |");
                                System.out.println("+----------------------------------------------------------+");

                                clienteLogado.verFilaPedidos(fila);
                                break;

                            case 9:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("| " + clienteLogado.getNome().toUpperCase() + " FINALIZANDO SESSÃO");
                                System.out.println("+----------------------------------------------------------+");
                                break;

                            default:
                                System.out.println("Opção inválida");
                                break;
                        }

                        System.out.println("\n\n");

                        // grava depois de cada acao
                        salvar(cadastroUsuarios, cardapio, fila);
                    }

                } else if (usuario instanceof Restaurante) {
                    Restaurante restauranteLogado = (Restaurante) usuario;

                    System.out.println("Bem-vindo, " + restauranteLogado.getNome());

                    int opcao = 0;

                    while (opcao != 9) {

                        System.out.println("\n");
                        System.out.println("+----------------------------------------------------------+");
                        System.out.println("|                    MENU DO RESTAURANTE                   |");
                        System.out.println("|                  " + restauranteLogado.getNome() + "                    |");
                        System.out.println("+----------------------------------------------------------+");
                        System.out.println("+----------------------------------------------------------+");
                        System.out.println("| CONSULTAR LISTA DE PRODUTOS: 1 | CADASTRAR PRODUTO: 2    |");
                        System.out.println("| EDITAR PRODUTO: 3              | REMOVER PRODUTO: 4      |");
                        System.out.println("| VER FILA DE PEDIDOS: 5         | AVANÇAR PEDIDO: 6       |");
                        System.out.println("| CANCELAR PEDIDO: 7             | ENCERRAR SESSÃO: 9      |");
                        System.out.println("+----------------------------------------------------------+");

                        opcao = sc.nextInt();

                        switch (opcao) {

                            case 1:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("|              CONSULTANDO LISTA DE PRODUTOS              |");
                                System.out.println("+----------------------------------------------------------+");

                                restauranteLogado.consultarCardapio(cardapio);
                                break;

                            case 2:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("|           INSERINDO UM NOVO PRODUTO NO CATÁLOGO          |");
                                System.out.println("+----------------------------------------------------------+");

                                System.out.println("Nome do produto:");
                                sc.nextLine();
                                String nome = sc.nextLine();

                                System.out.println("Preço do produto:");
                                BigDecimal preco = null;

                                while (preco == null) {
                                    if (sc.hasNextBigDecimal()) {
                                        preco = sc.nextBigDecimal();
                                        sc.nextLine();

                                        if (preco.compareTo(BigDecimal.ZERO) <= 0) {
                                            System.out.println("O preço deve ser maior que zero!");
                                            preco = null;
                                        }
                                    } else {
                                        System.out.println("Preço inválido! Digite um valor numérico:");
                                        sc.nextLine();
                                    }
                                }

                                int x1 = 0;
                                String stringbool = "";

                                while (x1 == 0) {
                                    System.out.println("O produto está disponível? sim: 1; não: 2");
                                    stringbool = sc.nextLine();

                                    if (stringbool.equals("1")) {
                                        x1 = 1;
                                    } else if (stringbool.equals("2")) {
                                        x1 = 1;
                                    } else {
                                        x1 = 0;
                                        System.out.println("Opção inválida!");
                                    }
                                }

                                boolean disponivel = stringbool.equals("1");

                                try {
                                    restauranteLogado.cadastrarProduto(cardapio, nome, preco, disponivel);
                                    System.out.println("Produto cadastrado com sucesso!");
                                } catch (ProdutoException e) {
                                    System.out.println("Erro: " + e.getMessage());
                                }

                                break;

                            case 3:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("|                   EDITANDO UM PRODUTO                   |");
                                System.out.println("+----------------------------------------------------------+");

                                restauranteLogado.editarProduto(cardapio);

                                System.out.println("Produto editado com sucesso!");
                                break;

                            case 4:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("|                  REMOVENDO UM PRODUTO                   |");
                                System.out.println("+----------------------------------------------------------+");

                                restauranteLogado.removerProduto(cardapio);
                                break;

                            case 5:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("|                  VER A FILA DE PEDIDOS                  |");
                                System.out.println("+----------------------------------------------------------+");

                                restauranteLogado.verFilaPedidos(fila);
                                break;

                            case 6:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("|                     AVANÇAR PEDIDO                       |");
                                System.out.println("+----------------------------------------------------------+");

                                System.out.println("Insira o ID do pedido:");
                                int idPedidoAvancar = sc.nextInt();

                                try {
                                    Pedido pedido = fila.buscarPorId(idPedidoAvancar);

                                    if (pedido == null) {
                                        System.out.println("Pedido não encontrado.");
                                        break;
                                    }

                                    restauranteLogado.avancarPedido(pedido);
                                    System.out.println("Status do pedido atualizado com sucesso!");

                                } catch (PedidoException e) {
                                    System.out.println("Erro: " + e.getMessage());
                                }

                                break;

                            case 7:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("|                    CANCELAR PEDIDO                       |");
                                System.out.println("+----------------------------------------------------------+");

                                System.out.println("Insira o ID do pedido:");
                                int idPedidoCancelar = sc.nextInt();

                                try {
                                    Pedido pedido = fila.buscarPorId(idPedidoCancelar);

                                    if (pedido == null) {
                                        System.out.println("Pedido não encontrado.");
                                        break;
                                    }

                                    restauranteLogado.cancelarPedido(pedido, fila);
                                    System.out.println("Pedido cancelado com sucesso!");

                                } catch (PedidoException e) {
                                    System.out.println("Erro: " + e.getMessage());
                                }

                                break;

                            case 9:
                                System.out.println("\n");
                                System.out.println("+----------------------------------------------------------+");
                                System.out.println("| " + restauranteLogado.getNome().toUpperCase() + " FINALIZANDO SESSÃO");
                                System.out.println("+----------------------------------------------------------+");

                                opcao = 9;
                                break;

                            default:
                                System.out.println("Opção inválida");
                                break;
                        }

                        System.out.println("\n\n");

                        // grava depois de cada acao
                        salvar(cadastroUsuarios, cardapio, fila);
                    }
                }

            } else if (x == 3) {
                sistemaLigado = false;
            }
        }

        // Testes
        /*
        try {

            // 0. Validação do produto
            System.out.println("\n 0. VALIDACAO DO PRODUTO (erros esperados)");

            try {
                rest.cadastrarProduto(cardapio, "   ", new BigDecimal("10.00"), true);
            } catch (ProdutoException e) {
                System.out.println("OK (nome vazio): " + e.getMessage());
            }

            try {
                rest.cadastrarProduto(cardapio, "Suco", BigDecimal.ZERO, true);
            } catch (ProdutoException e) {
                System.out.println("OK (preco zero): " + e.getMessage());
            }

            try {
                rest.cadastrarProduto(cardapio, "Suco", new BigDecimal("-5"), true);
            } catch (ProdutoException e) {
                System.out.println("OK (preco negativo): " + e.getMessage());
            }

            try {
                rest.cadastrarProduto(cardapio, "Suco", null, true);
            } catch (ProdutoException e) {
                System.out.println("OK (preco nulo): " + e.getMessage());
            }

            // 1. Cardápio
            System.out.println("\n 1. CARDAPIO (restaurante ve tudo, cliente so os disponiveis)");

            rest.cadastrarProduto(cardapio, "X-Burger", new BigDecimal("25.50"), true);
            rest.cadastrarProduto(cardapio, "Refrigerante", new BigDecimal("6.00"), true);
            rest.cadastrarProduto(cardapio, "Batata", new BigDecimal("12.00"), true);
            rest.cadastrarProduto(cardapio, "Pizza", new BigDecimal("45.00"), true);
            rest.cadastrarProduto(cardapio, "Sorvete", new BigDecimal("9.50"), false);

            System.out.println("-- visao do restaurante:");
            rest.consultarCardapio(cardapio);

            System.out.println("-- visao do cliente:");
            ana.consultarCardapio(cardapio);

            try {
                rest.cadastrarProduto(cardapio, " x-BURGER ", new BigDecimal("30.00"), true);
            } catch (ProdutoException e) {
                System.out.println("OK (nome repetido): " + e.getMessage());
            }

            // 2. Carrinho
            System.out.println("\n 2. CARRINHO (erros esperados)");

            ana.adicionarAoCarrinho(cardapio, "X-Burger");
            ana.adicionarAoCarrinho(cardapio, "Refrigerante");
            ana.adicionarAoCarrinho(cardapio, "Batata");

            try {
                ana.adicionarAoCarrinho(cardapio, "Pizza");
            } catch (CarrinhoException e) {
                System.out.println("OK (limite): " + e.getMessage());
            }

            try {
                ana.adicionarAoCarrinho(cardapio, "Sorvete");
            } catch (CarrinhoException e) {
                System.out.println("OK (indisponivel): " + e.getMessage());
            }

            try {
                ana.adicionarAoCarrinho(cardapio, "Lasanha");
            } catch (CarrinhoException e) {
                System.out.println("OK (nao existe): " + e.getMessage());
            }

            ana.removerDoCarrinho("Refrigerante");

            try {
                ana.removerDoCarrinho("Refrigerante");
            } catch (CarrinhoException e) {
                System.out.println("OK (nao esta no carrinho): " + e.getMessage());
            }

            ana.verCarrinho();

            // 3. Pedido comum + cartão
            System.out.println("\n===== 3. PEDIDO COMUM + CARTAO 3x =====");

            Pedido p1 = ana.fazerPedido(new EntregaComum(), new Cartao(3), fila);
            p1.exibir();

            // 4. Pedido turbo + Pix
            System.out.println("\n===== 4. PEDIDO TURBO + PIX =====");

            bruno.adicionarAoCarrinho(cardapio, "Pizza");
            Pedido p2 = bruno.fazerPedido(new EntregaTurbo(), new Pix(), fila);
            p2.exibir();

            // 5. Frete grátis
            System.out.println("\n===== 5. FRETE GRATIS NA COMUM =====");

            ana.adicionarAoCarrinho(cardapio, "x-burger");
            ana.adicionarAoCarrinho(cardapio, "PIZZA");

            Pedido p3 = ana.fazerPedido(new EntregaComum(), new Pix(), fila);
            p3.exibir();

            // 6. Erros no pedido
            System.out.println("\n===== 6. ERROS NO PEDIDO =====");

            ana.adicionarAoCarrinho(cardapio, "Refrigerante");

            try {
                ana.fazerPedido(new EntregaComum(), null, fila);
            } catch (PagamentoException e) {
                System.out.println("OK (sem pagamento): " + e.getMessage());
            }

            ana.removerDoCarrinho("Refrigerante");

            try {
                ana.fazerPedido(new EntregaComum(), new Pix(), fila);
            } catch (CarrinhoException e) {
                System.out.println("OK (carrinho vazio): " + e.getMessage());
            }

            try {
                new Cartao(5);
            } catch (PagamentoException e) {
                System.out.println("OK (parcelas): " + e.getMessage());
            }

            try {
                new Cartao(0);
            } catch (PagamentoException e) {
                System.out.println("OK (parcelas): " + e.getMessage());
            }

            // 7. Fila
            System.out.println("\n 7. FILA");

            System.out.println("Tamanho: " + fila.tamanho() + " | proximo: #" + fila.verProximo().getId());
            rest.verFilaPedidos(fila);

            System.out.println("buscarPorId(3) achou? " + (fila.buscarPorId(3) != null));
            System.out.println("buscarPorId(50) achou? " + (fila.buscarPorId(50) != null));

            // 8. Estados do pedido
            System.out.println("\n 8. ESTADOS DO PEDIDO");

            Pedido atual = rest.pegarProximoPedido(fila);
            System.out.println("Pegou o pedido #" + atual.getId() + " -> " + atual.getStatus());

            rest.avancarPedido(atual);
            System.out.println("avancou -> " + atual.getStatus());

            rest.avancarPedido(atual);
            System.out.println("avancou -> " + atual.getStatus());

            try {
                rest.cancelarPedido(atual, fila);
            } catch (PedidoException e) {
                System.out.println("OK (cancelar a caminho): " + e.getMessage());
            }

            rest.avancarPedido(atual);
            System.out.println("avancou -> " + atual.getStatus());

            try {
                rest.avancarPedido(atual);
            } catch (PedidoException e) {
                System.out.println("OK (avancar entregue): " + e.getMessage());
            }

            // 9. Cancelamento
            System.out.println("\n9. CANCELAR PEDIDO #1");

            rest.cancelarPedido(p1, fila);
            System.out.println("#1 -> " + p1.getStatus() + " | tamanho da fila: " + fila.tamanho());

            try {
                rest.cancelarPedido(p1, fila);
            } catch (PedidoException e) {
                System.out.println("OK (cancelar de novo): " + e.getMessage());
            }

            // 10. Fila vazia
            System.out.println("\n 10. ESVAZIANDO A FILA");

            rest.pegarProximoPedido(fila);

            try {
                rest.pegarProximoPedido(fila);
            } catch (FilaVaziaException e) {
                System.out.println("OK (fila vazia): " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("ERRO INESPERADO: " + e.getMessage());
        }
        */
    }
}
