// uma das entidades que vão usar o sistema
// vai fazer um carrinho, transformar em pedido e buscar um produto por nome (n id)
public class Cliente extends Entidade {

    private Carrinho carrinho = new Carrinho(); // cada cliente com seu carrinho

    public  void consultarCardapio(Cardapio c){
        c.percorrerDisponiveis();
    }

    Cliente(int id, String nome, String senha, String email){
        super(id, nome, senha, email);
    }

    // coisas do carrinho

    // procura o produto no cardapio pelo nome e coloca no carrinho (validacoes feitas no carrinho)
    public void adicionarAoCarrinho(Cardapio c, String nomeProduto) throws CarrinhoException {
        carrinho.adicionarProduto(c.buscarPorNome(nomeProduto));
    }

    public void removerDoCarrinho(String nomeProduto) throws CarrinhoException {
        carrinho.removerProduto(nomeProduto);
    }

    public void verCarrinho() {
        carrinho.exibir();
    }

    public void verFilaPedidos(FilaPedidos fila) {
        fila.consultar_meus_pedidos(this);
    }

    // transforma o carrinho em pedido e joga na fila. Depois esvazia o carrinho
    // trasnforma o carrinho em pedido, calcula subtotal e joga na fila dos pedidos
    //esvazia o carrinho criando um novo
    public Pedido fazerPedido(Entrega entrega, Pagamento pagamento, FilaPedidos fila)
            throws CarrinhoException, PagamentoException {
        Pedido pedido = new Pedido(this, carrinho, entrega, pagamento);
        fila.adicionar(pedido);
        carrinho = new Carrinho();
        return pedido;
    }

}
