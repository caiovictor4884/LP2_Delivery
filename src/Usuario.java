



public abstract class Usuario {
    int id;
    String nome;



    Usuario(int id, String nome){
        this.nome = nome;
        this.id = id;
    }

    public abstract void consultarCardapio(Cardapio c);
    
}
