import java.math.BigDecimal;
import java.math.RoundingMode;

//um item no cardadpio
public class Produto {

    private int id;
    private String nome;
    private BigDecimal preco; // dinheiro sempre em BigDecimal
    private boolean disponivel;

    // valida njome e preço
    public Produto(int id, String nome, BigDecimal preco) throws ProdutoException {
        validarNome(nome);
        validarPreco(preco);
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.disponivel = true;
    }

    // validadções   
    private static void validarNome(String nome) throws ProdutoException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new ProdutoException("O nome do produto não pode ser vazio.");
        }
    }

    private static void validarPreco(BigDecimal preco) throws ProdutoException {
        if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ProdutoException("O preço deve ser maior que zero.");
        }
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public BigDecimal getPreco() { return preco; }
    public boolean isDisponivel() { return disponivel; }

    public void setNome(String nome) throws ProdutoException {
        validarNome(nome);
        this.nome = nome;
    }

    public void setPreco(BigDecimal preco) throws ProdutoException {
        validarPreco(preco);
        this.preco = preco;
    }

    public void tornarDisponivel() { disponivel = true; }
    public void tornarIndisponivel() { disponivel = false; }

    public void exibir() {
        String status = disponivel ? "disponível" : "indisponível";
        System.out.println("[" + id + "] " + nome + " - R$ " + preco.setScale(2, RoundingMode.HALF_UP) + " (" + status + ")");
    }
}
