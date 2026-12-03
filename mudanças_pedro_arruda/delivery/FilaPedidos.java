import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

// fila dos pedidos (tem o comum e o turbo)
// (quem decide a ordem é o compareTo do Pedido)

public class FilaPedidos {

    private PriorityQueue<Pedido> pedidos = new PriorityQueue<>();

    public void adicionar(Pedido pedido) {
        pedidos.add(pedido);
    }

    // remover um pedido da fila (cancelado)
    public boolean remover(Pedido pedido) {
        return pedidos.remove(pedido);
    }

    // fila anda pra fretne tirando um peidido
    public Pedido proximo() throws FilaVaziaException {
        if (pedidos.isEmpty()) {
            throw new FilaVaziaException("Não tem nenhum pedido na fila.");
        }
        return pedidos.poll();
    }

    // ver qual o prox pedido (turos vão na frente)
    public Pedido verProximo() {
        return pedidos.peek();
    }

    public Pedido buscarPorId(int id) {
        for (Pedido p : pedidos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // copia da fila (usado pra gravar no arquivo)
    public ArrayList<Pedido> getPedidos() {
        return new ArrayList<>(pedidos);
    }

    public int tamanho() {
        return pedidos.size();
    }

    // consultar a fila (leva em consideração o priorityqueue nao percorrer ordenado)
    
    public void consultar() {
        if (pedidos.isEmpty()) {
            System.out.println("Fila de pedidos vazia.");
            return;
        }
        ArrayList<Pedido> ordenados = new ArrayList<>(pedidos);
        Collections.sort(ordenados);
        for (Pedido p : ordenados) {
            p.exibir();
        }
    }

    public void consultar_meus_pedidos(Cliente c) {
        if (pedidos.isEmpty()) {
            System.out.println("Fila de pedidos vazia.");
            return;
        }
        ArrayList<Pedido> ordenados = new ArrayList<>(pedidos);
        Collections.sort(ordenados);
        for (Pedido p : ordenados) {
            if(p.getCliente().equals(c)){
                p.exibir();
            }
            
        }
    }
}