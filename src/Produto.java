public class Produto {
    private final int id;
    private  String nome;
    private  double preco;
    private boolean disponivel;

    public Produto(int id, String nome, double preco) {
        this.id = id;
        this.disponivel = true;
        this.nome = nome;
        this.preco = preco;
    }

    // SET
    public void tornarIndisponivel() { disponivel = false; }
    public void tornarDisponivel() { disponivel = true; }
    public void setNome(String nome) { this.nome = nome; }
    public void setPreco(double preco) { this.preco = preco; }

    // GET
    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public boolean isDisponivel() { return disponivel; }

    //exibir

    public void exibir() {
    System.out.println("+--------------------------+");
    System.out.println("PRODUTO: " + nome);
    System.out.println("+--------------------------+");
    System.out.println("ID: " + id);
    System.out.println("Preço: R$ " + preco);
    System.out.println("Disponível: " + (disponivel ? "Sim" : "Não"));
    System.out.println("+--------------------------+");
}
}