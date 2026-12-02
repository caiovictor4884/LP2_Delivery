import java.math.BigDecimal;

// classe absrtrata para cartao e pix
public abstract class Pagamento {

    // recebe o total (subtotal + frete) e devolve o que o cliente vai pagar de verdade
    public abstract BigDecimal calcularValorFinal(BigDecimal total);

    public abstract String getTipo();
}
