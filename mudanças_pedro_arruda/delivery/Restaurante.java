import java.math.BigDecimal;

//adm do sistema praticamente (devia mudar o nome para refeltir isso)
// mexe no cardapio e cuida dos pedidos
public class Restaurante extends Entidade {

    Restaurante(int id, String nome, String senha, String email){
        super(id, nome, senha, email);
    }


    // ve todos os itens do cardapio (cliente so ve os disponiveis)
    public void consultarCardapio(Cardapio c){
        c.percorrer();
    }

    //criar , editar e remover produtos
    // quem faz o trabalho todo aqui é o cardapio
    public void cadastrarProduto(Cardapio c, String nome, BigDecimal preco, boolean disponivel) throws ProdutoException {
        c.adicionar(nome, preco, disponivel);
    }

    public void editarProduto(Cardapio c) {
        c.editar();
    }

    public void removerProduto(Cardapio c) {
        c.remover();
    }

    // pedidos 

    public void verFilaPedidos(FilaPedidos fila) {
        fila.consultar();
    }

    // puxa o prox pedido para ver qual preparar
    public Pedido pegarProximoPedido(FilaPedidos fila) throws FilaVaziaException {
        return fila.proximo();
    }

    public void avancarPedido(Pedido pedido) throws PedidoException {
        pedido.avancar();
    }

    // cancela o pedido e remove da fila
    public void cancelarPedido(Pedido pedido, FilaPedidos fila) throws PedidoException {
        pedido.cancelar();
        fila.remover(pedido);
    }
}
