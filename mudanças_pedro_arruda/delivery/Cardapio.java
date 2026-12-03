// imporatavoes
import java.util.Scanner;
import java.util.ArrayList;
import java.math.BigDecimal;


// classse cardapio -> meio obvio num delivery
// restaurante (como se fosse um adm) -> adicona, edita, remove, e percorre
// cliente -> consegue ver os produtos disponíveis e consgeu procurar por nome
public class Cardapio {

    private ArrayList<Produto> produtos = new ArrayList<>(); //objetos da classe produto
    private static int proximoId = 1; // controladdor ded ids (para nao repetir)

    // cadastra um produto novo no cardapio -> valida nome e preco e nao deixa nome repetido
    public void adicionar(String nome, BigDecimal preco, boolean disponivel) throws ProdutoException {
        
        //cria o produto
        Produto produto = new Produto(proximoId, nome, preco);

        // produtos com nomes diferentes
        if (buscarPorNome(produto.getNome()) != null) {
            throw new ProdutoException("Já existe um produto com o nome " + produto.getNome().trim() + ".");
        }

        proximoId++;

        if (disponivel) {
            produto.tornarDisponivel();
        } else {
            produto.tornarIndisponivel();
        }

        produtos.add(produto);
    }

    // copia da lista (usado na gravacao)
    public ArrayList<Produto> getProdutos() {
        return new ArrayList<>(produtos);
    }

    // recoloca o produto com o msm id que tinha (usado no carregamento)
    public void restaurar(int id, String nome, BigDecimal preco, boolean disponivel) throws ProdutoException {
        Produto produto = new Produto(id, nome, preco);

        if (disponivel) {
            produto.tornarDisponivel();
        } else {
            produto.tornarIndisponivel();
        }

        produtos.add(produto);

        if (id >= proximoId) {
            proximoId = id + 1;
        }
    }

    // >> cliente procura produto pelo nome, ignora maiusulcas ou minusculas e espaços nas pontas
    public Produto buscarPorNome(String nome) {
        if (nome == null) {
            return null;
        }
        for (Produto p : produtos) {
            if (p.getNome().trim().equalsIgnoreCase(nome.trim())) {
                return p;
            }
        }
        return null;
    }

    // procura um produto pelo id, devolve nul se não achar 
    // (o restaurante usa pra editar e remover)
    public Produto buscarPorId(int id) {
        for (Produto p : produtos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // metodo para remover -> remove o produto com base em um id recebido
    public void remover() {
        Produto produtoR = null; // produto a ser removido
        Scanner sc = new Scanner(System.in);

        System.out.println("ID do produto que deseja remover:");

        // se o id for invalido avisa
        if (!sc.hasNextInt()) {
            System.out.println("ID inválido.");
            sc.nextLine();
            return;
        }

        int id = sc.nextInt();
        sc.nextLine();

        // Localizar produto
        produtoR = buscarPorId(id);

        // so remove um produto se ele for achado pelo seu id
        if (produtoR != null) {
            produtos.remove(produtoR);
            System.out.println("Produto removido com sucesso!");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    // exibe todos os produtos (disponpiveis ou não) so o restaurante tem acesso, cliente não
    public void percorrer() {
        for (Produto p : produtos) {
            p.exibir();
        }
    }


    // metood para percorrer so os disponiveis, (para o cliente)
    public void percorrerDisponiveis() { // exibe so os disponíveis
        for (Produto p : produtos) {
            if (p.isDisponivel()) {
                p.exibir();
            }
        }
    }

    // alterar produtos cadastrados sem removelos
    public void editar() {

        Scanner sc = new Scanner(System.in);

        System.out.println("ID do produto que deseja editar:"); // recebe id

        if (!sc.hasNextInt()) {
            System.out.println("ID inválido.");
            sc.nextLine();
            return;
        }

        int id = sc.nextInt();
        sc.nextLine();

        // Localiza o produto
        Produto produtoE = buscarPorId(id);

        if (produtoE == null) { // se nao achar o produto com o id inputado
            System.out.println("Produto não encontrado.");
            return;
        }

        // Menu de edição
        int y = 1;

        while (y == 1) {

            produtoE.exibir();

            System.out.println(
                "Editar nome: 1\n" +
                "Editar preco: 2\n" +
                "Editar disponibilidade: 3\n" +
                "Terminar edição: 4"
            );

            if (!sc.hasNextInt()) {
                System.out.println("Opção inválida.");
                sc.nextLine();
                continue;
            }

            int x = sc.nextInt();
            sc.nextLine();

            if (x == 1) { // editar nome

                System.out.println("NOVO NOME DO PRODUTO");
                String nome = sc.nextLine();

                // validação do nome (setNome)
                // nao deixa trocar o nome para um ja sendo usado 

                Produto existente = buscarPorNome(nome);
                if (existente != null && existente != produtoE) {
                    System.out.println("Já existe um produto com o nome " + nome.trim() + ".");
                } else {
                    try {
                        produtoE.setNome(nome);
                    } catch (ProdutoException e) {
                        System.out.println(e.getMessage());
                    }
                }

            } else if (x == 2) { // editar preco

                System.out.println("NOVO PRECO DO PRODUTO");

                BigDecimal preco;

                try {
                    String textoPreco = sc.nextLine().replace(",", ".");
                    preco = new BigDecimal(textoPreco);
                } catch (NumberFormatException e) {
                    System.out.println("Preço inválido.");
                    continue;
                }

                // validar o preco (maior que 0)
                try {
                    produtoE.setPreco(preco);
                } catch (ProdutoException e) {
                    System.out.println(e.getMessage());
                }

            } else if (x == 3) { // disponibilidadde do produto

                System.out.println("PRODUTO ESTÁ DISPONÍVEL? SIM:1, NÃO:2");

                if (!sc.hasNextInt()) {
                    System.out.println("Opção inválida.");
                    sc.nextLine();
                    continue;
                }

                int numbool = sc.nextInt();
                sc.nextLine();

                if (numbool == 1) {
                    produtoE.tornarDisponivel();
                } else if (numbool == 2) {
                    produtoE.tornarIndisponivel();
                } else {
                    System.out.println("Opção inválida.");
                }

            } else if (x == 4) { // sair
                y = 2;

            } else {
                System.out.println("Opção inválida.");
            }
        }
    }

}
