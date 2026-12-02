import java.math.BigDecimal;

//esse aqruivo aqui é so pra teste


public class Main {

    public static void main(String[] args) {

        // objetos pros testes

        Cardapio cardapio = new Cardapio();
        FilaPedidos fila = new FilaPedidos();
        Cliente ana = new Cliente(1, "Ana");
        Cliente bruno = new Cliente(2, "Bruno");
        Restaurante rest = new Restaurante(100, "Face Burger");

        //try vai pegar os erros que nao foram esperado (tmb testo se sai os erros certos aqui)

        try {

            //  0. validacao do produto 
            System.out.println("\n 0. VALIDACAO DO PRODUTO (erros esperados) ");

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

            //  1. cardapio 
            System.out.println("\n 1. CARDAPIO (restaurante ve tudo, cliente so os disponiveis) ");

            rest.cadastrarProduto(cardapio, "X-Burger", new BigDecimal("25.50"), true);    // id 1
            rest.cadastrarProduto(cardapio, "Refrigerante", new BigDecimal("6.00"), true); // id 2
            rest.cadastrarProduto(cardapio, "Batata", new BigDecimal("12.00"), true);      // id 3
            rest.cadastrarProduto(cardapio, "Pizza", new BigDecimal("45.00"), true);       // id 4
            rest.cadastrarProduto(cardapio, "Sorvete", new BigDecimal("9.50"), false);     // id 5 (indisponivel)

            System.out.println("-- visao do restaurante:");
            rest.consultarCardapio(cardapio);

            System.out.println("-- visao do cliente:");
            ana.consultarCardapio(cardapio);

            // nome repetido 
            try {
                rest.cadastrarProduto(cardapio, " x-BURGER ", new BigDecimal("30.00"), true);
            } catch (ProdutoException e) {
                System.out.println("OK (nome repetido): " + e.getMessage());
            }

            //  2. carrinho 
            System.out.println("\n 2. CARRINHO (erros esperados) ");

            ana.adicionarAoCarrinho(cardapio, "X-Burger");
            ana.adicionarAoCarrinho(cardapio, "Refrigerante");
            ana.adicionarAoCarrinho(cardapio, "Batata");

            //carrinho cehio (3 produtos) pizza n entra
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

            // remover 2 vezes msm parada
            ana.removerDoCarrinho("Refrigerante");
            try {
                ana.removerDoCarrinho("Refrigerante");
            } catch (CarrinhoException e) {
                System.out.println("OK (nao esta no carrinho): " + e.getMessage());
            }

            ana.verCarrinho(); // x burger + batata = 37.50

            //  3. pedido comum + cartao 
            System.out.println("\n===== 3. PEDIDO COMUM + CARTAO 3x =====");
            // 37.50 + 8.00 de frete = 45.50, mais 4% de juros = 47.32
            Pedido p1 = ana.fazerPedido(new EntregaComum(), new Cartao(3), fila);
            p1.exibir();

            //  4. pedido turbo + pix 
            System.out.println("\n===== 4. PEDIDO TURBO + PIX =====");
            // 45.00 + 15.00 de frete = 60.00, menos 5% = 57.00
            bruno.adicionarAoCarrinho(cardapio, "Pizza");
            Pedido p2 = bruno.fazerPedido(new EntregaTurbo(), new Pix(), fila);
            p2.exibir();

            //  5. frete gratis 
            System.out.println("\n===== 5. FRETE GRATIS NA COMUM (subtotal 70.50 >= 60.00) =====");
            ana.adicionarAoCarrinho(cardapio, "x-burger");
            ana.adicionarAoCarrinho(cardapio, "  PIZZA ");
            Pedido p3 = ana.fazerPedido(new EntregaComum(), new Pix(), fila);
            p3.exibir();

            //  6. erros no pedido 
            System.out.println("\n===== 6. ERROS NO PEDIDO =====");

            // pedido sem forma de pagamento
            ana.adicionarAoCarrinho(cardapio, "Refrigerante");
            try {
                ana.fazerPedido(new EntregaComum(), null, fila);
            } catch (PagamentoException e) {
                System.out.println("OK (sem pagamento): " + e.getMessage());
            }

            // tira o refrigerante pra testar o carrinho vazio
            ana.removerDoCarrinho("Refrigerante");
            try {
                ana.fazerPedido(new EntregaComum(), new Pix(), fila);
            } catch (CarrinhoException e) {
                System.out.println("OK (carrinho vazio): " + e.getMessage());
            }

            // parcelas invalidas no cartao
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

            //  7. fila 
            System.out.println("\n 7. FILA (turbo #2 tem que vir antes dos comuns #1 e #3)");

            System.out.println("Tamanho: " + fila.tamanho() + " | proximo: #" + fila.verProximo().getId());
            rest.verFilaPedidos(fila);

            System.out.println("buscarPorId(3) achou? " + (fila.buscarPorId(3) != null));
            System.out.println("buscarPorId(50) achou? " + (fila.buscarPorId(50) != null));

            //  8. estados do pedido 
            System.out.println("\n 8. ESTADOS DO PEDIDO ");

            // pega o primeiro da fila (tem que ser o turbo)
            Pedido atual = rest.pegarProximoPedido(fila);
            System.out.println("Pegou o pedido #" + atual.getId() + " -> " + atual.getStatus());

            rest.avancarPedido(atual);
            System.out.println("avancou -> " + atual.getStatus());

            rest.avancarPedido(atual);
            System.out.println("avancou -> " + atual.getStatus());

            // agora ta a caminho, entao nao pode mais cancelar
            try {
                rest.cancelarPedido(atual, fila);
            } catch (PedidoException e) {
                System.out.println("OK (cancelar a caminho): " + e.getMessage());
            }

            rest.avancarPedido(atual);
            System.out.println("avancou -> " + atual.getStatus());

            // ja foi entregue, nao tem pra onde avancar
            try {
                rest.avancarPedido(atual);
            } catch (PedidoException e) {
                System.out.println("OK (avancar entregue): " + e.getMessage());
            }

            //  9. cancelamento 
            System.out.println("\n9. CANCELAR PEDIDO #1 (ainda em preparacao) ");

            rest.cancelarPedido(p1, fila);
            System.out.println("#1 -> " + p1.getStatus() + " | tamanho da fila: " + fila.tamanho());

            // cancelar o mesmo pedido de novo
            try {
                rest.cancelarPedido(p1, fila);
            } catch (PedidoException e) {
                System.out.println("OK (cancelar de novo): " + e.getMessage());
            }

            //  10. fila vazia 
            System.out.println("\n 10. ESVAZIANDO A FILA ");

            rest.pegarProximoPedido(fila); // tira o #3, ultimo que sobrou

            try {
                rest.pegarProximoPedido(fila);
            } catch (FilaVaziaException e) {
                System.out.println("OK (fila vazia): " + e.getMessage());
            }

            //  parte com digitacao 
            // vai tirando UMA POR VER do //, compila e rodad
            // rest.editarProduto(cardapio);
            // rest.removerProduto(cardapio);

        } catch (Exception e) {
            // se chegou aqui, algum teste que nao era pra dar erro deu erro
            System.out.println("ERRO INESPERADO: " + e.getMessage());
        }
    }
}