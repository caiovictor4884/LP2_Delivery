import java.math.BigDecimal;
import java.math.RoundingMode;

// pix vai ter 5% de desconto
public class Pix extends Pagamento {

    private static final BigDecimal DESCONTO = new BigDecimal("0.05"); // 5% de desconto

    @Override
    public BigDecimal calcularValorFinal(BigDecimal total) {
        return total.subtract(total.multiply(DESCONTO)).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String getTipo() { return "Pix"; }
}
