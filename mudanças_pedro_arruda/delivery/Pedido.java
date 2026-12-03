import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;

// cliente + carrinho + entrega + pagamento
// comaprable para saber quem vai sair primerio (pedidos comuns e pedidos turbo)
// se a prioridade for igual, o pedido mais antigo (menor id) vai primeiro
public class Pedido implements Comparable<Pedido> {

    private static int proximoId = 1;

    private int id;
    private Cliente cliente;
    private Carrinho carrinho;
    private Entrega entrega;
    private Pagamento pagamento;
    private StatusPedido status;

    // valores calculados uma vez so, na hora que o pedido é criado
    private BigDecimal subtotal;
    private BigDecimal frete;
    private BigDecimal valorFinal;

    public Pedido(Cliente cliente, Carrinho carrinho, Entrega entrega, Pagamento pagamento)
            throws CarrinhoException, PagamentoException {
        carrinho.validarLimite(); // carrinho vazio nao vira pedido
        if (pagamento == null) {
            throw new PagamentoException("O pedido precisa de uma forma de pagamento.");
        }

        this.id = proximoId++;
        this.cliente = cliente;
        this.carrinho = carrinho;
        this.entrega = entrega;
        this.pagamento = pagamento;
        this.status = StatusPedido.PREPARACAO;

        this.subtotal = carrinho.calcularSubtotal();
        this.frete = entrega.calcularFrete(subtotal);
        this.valorFinal = pagamento.calcularValorFinal(subtotal.add(frete));
    }

    public int getId() { return id; }
    public StatusPedido getStatus() { return status; }
    public Cliente getCliente() {return cliente;}

    // gettes para gravaçao no .txt
    public Entrega getEntrega() { return entrega; }
    public Pagamento getPagamento() { return pagamento; }
    public ArrayList<Produto> getProdutos() { return carrinho.getProdutos(); }

    // usado ao carregar do arquivo: refaz o pedido com o mesmo id e status que ele tinha
    // carrega do arquivo refazendo pedido igual a como está lá, (receita de bolo)
    public static Pedido restaurar(int id, Cliente cliente, ArrayList<Produto> produtos,
                                   Entrega entrega, Pagamento pagamento, StatusPedido status)
            throws CarrinhoException, PagamentoException {
        Carrinho carrinho = new Carrinho();
        for (Produto p : produtos) {
            carrinho.adicionarProduto(p);
        }

        int proximoIdAntes = proximoId; //guarda o contador porque o construtor ja usou o id
        Pedido pedido = new Pedido(cliente, carrinho, entrega, pagamento);
        pedido.id = id;
        pedido.status = status;
        proximoId = proximoIdAntes;
        if (id >= proximoId) {
            proximoId = id + 1;
        }
        return pedido;
    }

    // estados passam um de cada vez sem pular
    // preparação -> aguardando entregador -> a caminho -> entregue
    public void avancar() throws PedidoException {
        switch (status) {
            case PREPARACAO:
                status = StatusPedido.AGUARDANDO_ENTREGADOR;
                break;
            case AGUARDANDO_ENTREGADOR:
                status = StatusPedido.A_CAMINHO;
                break;
            case A_CAMINHO:
                status = StatusPedido.ENTREGUE;
                break;
            default:
                throw new PedidoException("O pedido " + id + " já está " + status + " e não pode avançar.");
        }
    }

    //so é possivel cancelar antes ded sair para a entrega
    public void cancelar() throws PedidoException {
        if (status == StatusPedido.A_CAMINHO || status == StatusPedido.ENTREGUE) {
            throw new PedidoException("O pedido " + id + " está " + status + " e não pode ser cancelado.");
        }
        if (status == StatusPedido.CANCELADO) {
            throw new PedidoException("O pedido " + id + " já foi cancelado.");
        }
        status = StatusPedido.CANCELADO;
    }

    @Override
    public int compareTo(Pedido outro) {
        int comparacao = Integer.compare(entrega.getPrioridade(), outro.entrega.getPrioridade());
        if (comparacao != 0) {
            return comparacao;
        }
        return Integer.compare(id, outro.id);
    }

    public void exibir() {
        System.out.println("+--------------------------+");
        System.out.println("PEDIDO #" + id + " - " + cliente.getNome() + " - " + status);
        for (Produto p : carrinho.getProdutos()) {
            System.out.println("- " + p.getNome() + " - R$ " + p.getPreco().setScale(2, RoundingMode.HALF_UP));
        }
        System.out.println("Entrega " + entrega.getTipo() + " (~" + entrega.getTempoEstimadoMin() + " min)");
        System.out.println("Subtotal: R$ " + subtotal.setScale(2, RoundingMode.HALF_UP));
        System.out.println("Frete: R$ " + frete.setScale(2, RoundingMode.HALF_UP));
        System.out.println("Pagamento: " + pagamento.getTipo() + " -> Total: R$ " + valorFinal);
        System.out.println("+--------------------------+");
    }
}