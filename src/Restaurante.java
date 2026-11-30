import java.util.Scanner;

public class Restaurante extends  Usuario{
    


    public  void consultarCardapio(Cardapio c){
        System.out.println("+--------------------------+");
        System.out.println("CARDAPIO");
        c.percorrer();
        System.out.println("+--------------------------+");
    }

    public void editarCardapio(Cardapio c){
         Scanner sc = new Scanner(System.in);

        int cond = 1;
        while(cond ==1){
            consultarCardapio(c);
            System.out.println("Inserir produto: 1 \nEditar produto: 2 \nRemover produto: 3\n Terminar edicao: 4");
            int x = sc.nextInt();

            if (x == 1) {
                c.inserir();
            } else if (x == 2) {
                c.editar();
            } else if (x == 3) {
                c.remover();
            } else if (x == 4) {
                cond = 0;
            }
        }
       

    }

    Restaurante(int id, String nome){
        super(id, nome);
    }




}
