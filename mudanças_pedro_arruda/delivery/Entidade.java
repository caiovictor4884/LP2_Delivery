// classe abstrata para as 2 entidade que vão usar o sistema: o cliente que vai fazer os pedidos e o restaurante que é tipo um adm do sistema (provavelmente devia mudar esse nome btw)
// bem simplesona pq é so a abstrata msm

//ATENÇÂO GRUPO: tem umas paradas aqui que vão ser pra quem for implementar o sistema de login, por enquanto nada no sistema usa o id e nome do cliente ou restaurante, mas o login vai
public abstract class Entidade {
    
    private int id;
    private String nome;

    Entidade(int id, String nome){
        this.nome = nome;
        this.id = id;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }

    public abstract void consultarCardapio(Cardapio c);

}
