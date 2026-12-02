import java.math.BigDecimal;

// classe abstrata das entregas (comum e turbo) vai mudar como se calcula frete e prioridade na fila
public abstract class Entrega {

    // cada tipo calcula o frete do seu jeito 
    public abstract BigDecimal calcularFrete(BigDecimal subtotal);

    // maneor numero -> maior prioridade -> turbo na frente
    public abstract int getPrioridade();

    public abstract int getTempoEstimadoMin();

    public abstract String getTipo();
}
