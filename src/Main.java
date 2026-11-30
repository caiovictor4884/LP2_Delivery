
import java.util.List;
import java.util.Scanner;


public class Main{


    public static void main(String[] args) {

        Restaurante restaurante1 = new Restaurante(1,"restaurante1");
        Cardapio cardapio1 = new Cardapio();
        Cliente cliente1 = new Cliente(2,"joão");
        
        restaurante1.editarCardapio(cardapio1);
        System.out.println("+-------------------------------------------------------------------------------------------------------------------------------------------------------------------+");
        restaurante1.consultarCardapio(cardapio1);
        System.out.println("+-------------------------------------------------------------------------------------------------------------------------------------------------------------------+");
        cliente1.consultarCardapio(cardapio1);
    }

}
   
