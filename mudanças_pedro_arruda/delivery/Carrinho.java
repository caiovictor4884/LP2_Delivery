// importacoes
import java.util.ArrayList;
import java.math.BigDecimal;
import java.math.RoundingMode;

// carrinho do cliente: de 1 a 3 produtos (regra do diagrama)
//
public class Carrinho {

    private static final int LIMITE = 3; //limite de 3 produtos
    private ArrayList<Produto> produtos = new ArrayList<>(); // lista ded produtos no carrinho

    // para adicinoar o produto ele tem q existir, estar disponivel e caber no carrinho
    public void adicionarProduto(Produto p) throws CarrinhoException {
        if (p == null) {
            throw new CarrinhoException("Produto não encontrado no cardápio.");
        }
        if (!p.isDisponivel()) {
            throw new CarrinhoException("O produto " + p.getNome() + " está indisponível.");
        }
        if (produtos.size() >= LIMITE) {
            throw new CarrinhoException("O carrinho já tem " + LIMITE + " produtos (limite).");
        }
        produtos.add(p);
    }


    // remove pelo nome do produto (ignora maisuclas e espaços nas pontas)
    public void removerProduto(String nome) throws CarrinhoException {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getNome().trim().equalsIgnoreCase(nome.trim())) {
                produtos.remove(i);
                return;
            }
        }
        throw new CarrinhoException("Esse produto não está no carrinho.");
    }

    // soma dos precos (big decimal pra nao dar pau)
    public BigDecimal calcularSubtotal() {
        BigDecimal soma = BigDecimal.ZERO;
        for (Produto p : produtos) {
            soma = soma.add(p.getPreco());
        }
        return soma;
    }

    // confere se o carrinho ta vazio 
    public void validarLimite() throws CarrinhoException {
        if (produtos.isEmpty()) {
            throw new CarrinhoException("O carrinho está vazio.");
        }
    }

    // (bem importante) copia da lista de produtos para geral poder ver sem lascar a lista ede produtos original
    // encapsulamento
    public ArrayList<Produto> getProdutos() {
        return new ArrayList<>(produtos);
    }

    // exibe as coisas do carrinho (nomes, precos, quantidadde e subtotal da compra)
    public void exibir() {
        System.out.println("+--------------------------+");
        System.out.println("CARRINHO (" + produtos.size() + "/" + LIMITE + ")");
        for (Produto p : produtos) {
            System.out.println("- [" + p.getId() + "] " + p.getNome() + " - R$ " + p.getPreco().setScale(2, RoundingMode.HALF_UP));
        }
        System.out.println("Subtotal: R$ " + calcularSubtotal().setScale(2, RoundingMode.HALF_UP));
        System.out.println("+--------------------------+");
    }
}
