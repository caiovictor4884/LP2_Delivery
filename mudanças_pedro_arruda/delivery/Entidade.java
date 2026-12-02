// classe abstrata para as 2 entidade que vão usar o sistema: o cliente que vai fazer os pedidos e o restaurante que é tipo um adm do sistema (provavelmente devia mudar esse nome btw)
// bem simplesona pq é so a abstrata msm

//ATENÇÂO GRUPO: tem umas paradas aqui que vão ser pra quem for implementar o sistema de login, por enquanto nada no sistema usa o id e nome do cliente ou restaurante, mas o login vai
public abstract class Entidade {
    
    private int id;
    private String nome;
    private String senha; //depois trocar para senhaHash
    private String email; //esse naõ pode ser repetir;


    Entidade(int id, String nome, String senha, String email){
        this.nome = nome;
        this.id = id;
        this.senha = senha;
        this.email = email;
    }

    public String getSenha() { return senha; }

    public void setSenha(String senha) {
        this.senha = senha;
    }

        public String getEmail() { return email; }

    public void setEmail(String email) {
        this.email = email;
    }

    



    public int getId() { return id; }
    public String getNome() { return nome; }

    public abstract void consultarCardapio(Cardapio c);
    public abstract void verFilaPedidos(FilaPedidos fila);

}
