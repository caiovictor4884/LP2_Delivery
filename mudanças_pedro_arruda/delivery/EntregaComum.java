import java.math.BigDecimal;

// entrega paddrão: frete fixo exceto se for pedido caro, ai zera
public class EntregaComum extends Entrega {

    private static final BigDecimal FRETE_FIXO = new BigDecimal("8.00");
    private static final BigDecimal FRETE_GRATIS_ACIMA = new BigDecimal("60.00"); // subtotal aciam disso n paga frete

    @Override
    public BigDecimal calcularFrete(BigDecimal subtotal) {
        if (subtotal.compareTo(FRETE_GRATIS_ACIMA) >= 0) {
            return BigDecimal.ZERO;
        }
        return FRETE_FIXO;
    }

    @Override
    public int getPrioridade() { return 2; }

    @Override
    public int getTempoEstimadoMin() { return 60; }

    @Override
    public String getTipo() { return "Comum"; }
}
