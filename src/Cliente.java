public class Cliente extends Usuario {


    public  void consultarCardapio(Cardapio c){
        c.percorrerDisponiveis();
    }

    Cliente(int id, String nome){
        super(id, nome);
    }


}
