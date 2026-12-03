import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;

// grava e carrega o sistema em arquivos de texto, na pasta "dados":
// usuarios.txt, cardapio.txt e pedidos.txt 
// uma linha por registro, separados por ";"
public class GerenciadorArquivos {

    private static final String PASTA = "dados";
    private static final String ARQ_USUARIOS = PASTA + "/usuarios.txt";
    private static final String ARQ_CARDAPIO = PASTA + "/cardapio.txt";
    private static final String ARQ_PEDIDOS = PASTA + "/pedidos.txt";

    //gravar

    public static void salvarTudo(ArrayList<Entidade> usuarios, Cardapio cardapio, FilaPedidos fila)
            throws PersistenciaException {
        salvarUsuarios(usuarios);
        salvarCardapio(cardapio);
        salvarPedidos(fila);
    }

    // salvar usuario
    // tipo ; id; nome ; senha; email
    public static void salvarUsuarios(ArrayList<Entidade> usuarios) throws PersistenciaException {
        ArrayList<String> linhas = new ArrayList<>();
        for (Entidade e : usuarios) {
            String tipo = "CLIENTE";
            if (e instanceof Restaurante) {
                tipo = "RESTAURANTE";
            }
            linhas.add(tipo + ";" + e.getId() + ";" + limpar(e.getNome()) + ";" + limpar(e.getSenha()) + ";" + limpar(e.getEmail()));
        }
        gravar(ARQ_USUARIOS, linhas);
    }

    // salvar produto no cardapio
    //  id; nome; preco ; disponivel

    public static void salvarCardapio(Cardapio cardapio) throws PersistenciaException {
        ArrayList<String> linhas = new ArrayList<>();
        for (Produto p : cardapio.getProdutos()) {
            linhas.add(p.getId() + ";" + limpar(p.getNome()) + ";" + p.getPreco().toPlainString() + ";" + p.isDisponivel());
        }
        gravar(ARQ_CARDAPIO, linhas);
    }

    // salvar pedidos
    // di, idCliente, status, tipo da entrega,tipo do pagamento, parcelas, quantiade de itens, informações produto (idporodduto, nome e preco de cada item)
    // os itens guardam o nome e o preco da hora da compra

    public static void salvarPedidos(FilaPedidos fila) throws PersistenciaException {
        ArrayList<String> linhas = new ArrayList<>();
        for (Pedido p : fila.getPedidos()) {

            String entrega = "COMUM";
            if (p.getEntrega() instanceof EntregaTurbo) {
                entrega = "TURBO";
            }

            String pagamento = "PIX";
            int parcelas = 0;
            if (p.getPagamento() instanceof Cartao) {
                pagamento = "CARTAO";
                parcelas = ((Cartao) p.getPagamento()).getParcelas();
            }

            ArrayList<Produto> itens = p.getProdutos();

            String linha = p.getId() + ";" + p.getCliente().getId() + ";" + p.getStatus().name() + ";"
                    + entrega + ";" + pagamento + ";" + parcelas + ";" + itens.size();

            for (Produto item : itens) {
                linha += ";" + item.getId() + ";" + limpar(item.getNome()) + ";" + item.getPreco().toPlainString();
            }
            linhas.add(linha);
        }
        gravar(ARQ_PEDIDOS, linhas);
    }

    // carregar

    // se o arquivo ainda nao existe solta lista vazia
    public static ArrayList<Entidade> carregarUsuarios() throws PersistenciaException {
        ArrayList<Entidade> usuarios = new ArrayList<>();
        ArrayList<String> linhas = ler(ARQ_USUARIOS);

        for (int i = 0; i < linhas.size(); i++) {
            if (linhas.get(i).trim().isEmpty()) {
                continue;
            }
            try {
                String[] c = linhas.get(i).split(";");
                int id = Integer.parseInt(c[1]);

                if (c[0].equals("RESTAURANTE")) {
                    usuarios.add(new Restaurante(id, c[2], c[3], c[4]));
                } else {
                    usuarios.add(new Cliente(id, c[2], c[3], c[4]));
                }
            } catch (Exception e) {
                throw new PersistenciaException("Erro em " + ARQ_USUARIOS + " (linha " + (i + 1) + ")");
            }
        }
        return usuarios;
    }

    public static void carregarCardapio(Cardapio cardapio) throws PersistenciaException {
        ArrayList<String> linhas = ler(ARQ_CARDAPIO);

        for (int i = 0; i < linhas.size(); i++) {
            if (linhas.get(i).trim().isEmpty()) {
                continue;
            }
            try {
                String[] c = linhas.get(i).split(";");
                int id = Integer.parseInt(c[0]);
                BigDecimal preco = new BigDecimal(c[2]);
                boolean disponivel = Boolean.parseBoolean(c[3]);

                cardapio.restaurar(id, c[1], preco, disponivel);
            } catch (Exception e) {
                throw new PersistenciaException("Erro em " + ARQ_CARDAPIO + " (linha " + (i + 1) + ")");
            }
        }
    }

    // carrega pedidos, precisa da lista dos usuaarios para acahr o cliente de cada pedido
    public static void carregarPedidos(FilaPedidos fila, ArrayList<Entidade> usuarios) throws PersistenciaException {
        ArrayList<String> linhas = ler(ARQ_PEDIDOS);

        for (int i = 0; i < linhas.size(); i++) {
            if (linhas.get(i).trim().isEmpty()) {
                continue;
            }
            try {
                String[] c = linhas.get(i).split(";");

                int id = Integer.parseInt(c[0]);
                Cliente cliente = buscarCliente(usuarios, Integer.parseInt(c[1]));
                StatusPedido status = StatusPedido.valueOf(c[2]);

                Entrega entrega = new EntregaComum();
                if (c[3].equals("TURBO")) {
                    entrega = new EntregaTurbo();
                }

                Pagamento pagamento = new Pix();
                if (c[4].equals("CARTAO")) {
                    pagamento = new Cartao(Integer.parseInt(c[5]));
                }

                // cada item ocupa 3 campos (id, nome, preco), a partir do 7
                int qtd = Integer.parseInt(c[6]);
                ArrayList<Produto> itens = new ArrayList<>();
                for (int k = 0; k < qtd; k++) {
                    int pos = 7 + k * 3;
                    itens.add(new Produto(Integer.parseInt(c[pos]), c[pos + 1], new BigDecimal(c[pos + 2])));
                }

                fila.adicionar(Pedido.restaurar(id, cliente, itens, entrega, pagamento, status));

            } catch (Exception e) {
                throw new PersistenciaException("Erro em " + ARQ_PEDIDOS + " (linha " + (i + 1) + ")");
            }
        }
    }

    // auxiliares

    // acha o cliente pelo id (o pedido tem que apontar pro mesmo objeto cliente da lista)
    // acaha o cliente pelo ID
    private static Cliente buscarCliente(ArrayList<Entidade> usuarios, int id) {
        for (Entidade e : usuarios) {
            if (e.getId() == id && e instanceof Cliente) {
                return (Cliente) e;
            }
        }
        throw new IllegalArgumentException("cliente nao encontrado");
    }

    // troca ";" por "," no texto pra nao atrapalhar a separacao dos campos
    // troca / po , pra n dar pau em nada
    private static String limpar(String texto) {
        return texto.replace(";", ",");
    }

    private static void gravar(String caminho, ArrayList<String> linhas) throws PersistenciaException {
        try {
            new File(PASTA).mkdirs(); // cria  apasta de dados
            PrintWriter escritor = new PrintWriter(new FileWriter(caminho));
            for (String linha : linhas) {
                escritor.println(linha);
            }
            escritor.close();
        } catch (IOException e) {
            throw new PersistenciaException("Nao foi possivel gravar " + caminho);
        }
    }

    private static ArrayList<String> ler(String caminho) throws PersistenciaException {
        ArrayList<String> linhas = new ArrayList<>();
        File arquivo = new File(caminho);

        if (!arquivo.exists()) {
            return linhas;
        }
        try {
            Scanner leitor = new Scanner(arquivo);
            while (leitor.hasNextLine()) {
                linhas.add(leitor.nextLine());
            }
            leitor.close();
        } catch (FileNotFoundException e) {
            throw new PersistenciaException("Nao foi possivel ler " + caminho);
        }
        return linhas;
    }
}