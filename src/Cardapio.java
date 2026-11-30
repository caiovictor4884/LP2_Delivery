import java.util.Scanner;
import java.util.ArrayList;

public class Cardapio {

    private ArrayList<Produto> produtos = new ArrayList<>();
    private static int proximoId = 1;

    public void inserir() {
        Scanner sc = new Scanner(System.in);

        String nome;
        double preco;

        System.out.println("NOME DO PRODUTO");
        nome = sc.nextLine();

        System.out.println("PRECO DO PRODUTO");
        preco = sc.nextDouble();

        System.out.println("PRODUTO ESTÁ DISPONÍVEL? SIM:1, NÃO:2");
        int x = sc.nextInt();

        Produto produto = new Produto(proximoId++, nome, preco);

        if (x == 1) {
            produto.tornarDisponivel();
        } else if (x == 2) {
            produto.tornarIndisponivel();
        }

        produtos.add(produto);
    }

    public void remover() {
        Produto produtoR = null;
         Scanner sc = new Scanner(System.in);
        System.out.println("ID do produto que deseja remover:");
        int id = sc.nextInt();
        sc.nextLine();

        // Localizar produto
        for (Produto prod : produtos) {
            if (prod.getId() == id) {
                produtoR = prod;
                break;
            }
        }
        produtos.remove(produtoR);
    }

    public void percorrer() {
        for (Produto p : produtos) {
            p.exibir();
        }
    }

    public void percorrerDisponiveis() {
        for (Produto p : produtos) {
            if(p.isDisponivel()){
                p.exibir();
            }

        }
    }


    public void editar() {

        Scanner sc = new Scanner(System.in);

        System.out.println("ID do produto que deseja editar:");
        int id = sc.nextInt();
        sc.nextLine();

        Produto produtoE = null;

        // Localizar produto
        for (Produto prod : produtos) {
            if (prod.getId() == id) {
                produtoE = prod;
                break;
            }
        }

        if (produtoE == null) {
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

            int x = sc.nextInt();
            sc.nextLine();

            if (x == 1) {

                System.out.println("NOVO NOME DO PRODUTO");
                String nome = sc.nextLine();

                produtoE.setNome(nome);

            } else if (x == 2) {

                System.out.println("NOVO PRECO DO PRODUTO");
                double preco = sc.nextDouble();

                produtoE.setPreco(preco);

            } else if (x == 3) {

                System.out.println("PRODUTO ESTÁ DISPONÍVEL? SIM:1, NÃO:2");
                int numbool = sc.nextInt();

                if (numbool == 1) {
                    produtoE.tornarDisponivel();
                } else if (numbool == 2) {
                    produtoE.tornarIndisponivel();
                }

            } else if (x == 4) {
                y = 2;
            }
        }
    }

}