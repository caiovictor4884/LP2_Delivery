import java.math.BigDecimal;

// entrega rurbo: preferencia maior na fila so que é masi cara e nunca gratis
public class EntregaTurbo extends Entrega {

    private static final BigDecimal FRETE_BASE = new BigDecimal("8.00");
    private static final BigDecimal TAXA_TURBO = new BigDecimal("7.00");

    @Override
    public BigDecimal calcularFrete(BigDecimal subtotal) {
        return FRETE_BASE.add(TAXA_TURBO); // sem frete gratis
    }

    @Override
    public int getPrioridade() { return 1; }

    @Override
    public int getTempoEstimadoMin() { return 20; }

    @Override
    public String getTipo() { return "Turbo"; }
}
