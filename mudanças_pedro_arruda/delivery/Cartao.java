import java.math.BigDecimal;
import java.math.RoundingMode;

// cartao poded parcelar ate 3 vezes, 2% de juros por parcela adicional
public class Cartao extends Pagamento {

    private static final int MAX_PARCELAS = 3;
    private static final BigDecimal JUROS_POR_PARCELA = new BigDecimal("0.02"); 
    private int parcelas;

    public Cartao(int parcelas) throws PagamentoException {
        if (parcelas < 1 || parcelas > MAX_PARCELAS) {
            throw new PagamentoException("Parcelas inválidas: tem que ser de 1 a " + MAX_PARCELAS + ".");
        }
        this.parcelas = parcelas;
    }

    @Override
    public BigDecimal calcularValorFinal(BigDecimal total) {
        BigDecimal juros = JUROS_POR_PARCELA.multiply(BigDecimal.valueOf(parcelas - 1));
        return total.add(total.multiply(juros)).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String getTipo() { return "Cartão em " + parcelas + "x"; }

    // usado pra gravar no arquivo
    public int getParcelas() { return parcelas; }
}