import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class SistemaAutenticacao {
    
        ArrayList<Entidade> cadastroUsuarios;
        //Depois apenas troque senha por senhahash em usuario(entidade)

        private boolean emailExiste(String email){
            for(Entidade e: cadastroUsuarios){
                if(    (e.getEmail() ).equals(email)    ){
                    return true;
                }
            }
            return false;
        }

        Entidade usuario_login(){
        String emailAtual = null;
        String senhaAtual = null;
        Entidade entidadeAtual =  null;

        Scanner sc = new Scanner(System.in);

        //encontrando um email que possa vazer login
        int ea = 0;
        while(ea == 0){
            System.out.println("Insira seu email");
            emailAtual = sc.nextLine();
            if(!(emailAtual.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))){
                System.out.println("formato de email inválido");
            }else if(!(emailExiste(emailAtual))){
                System.out.println("Esse email não tem cadastro no sistema");
            }else{
                ea= 1;
            }
        }

        //Encontrando o usuário que possui esse email 
        for( Entidade e : cadastroUsuarios){
            if ( e.getEmail().equals(emailAtual)){
                entidadeAtual = e;
                break;
            }
        }

        //conferindo se o input da senha confere com a senha do usuário 
        int sa = 0;
        while(sa ==  0 ){
            System.out.println("Insira sua senha");
            senhaAtual = sc.nextLine();
            if( senhaAtual.equals(entidadeAtual.getSenha())){
                sa = 1;
            }else{
                System.out.println("Senha incorreta, tente novamente");
            }
        }
        return entidadeAtual;
        }

        void  cadastrar_cliente(){

        Scanner sc = new Scanner(System.in);

        System.out.println("Insira seu nome");
        String nomeAtual = sc.nextLine();
        
        
        String emailAtual = null;
        int em = 0;
        while(em == 0){
            System.out.println("Insira seu email");
             emailAtual = sc.nextLine();
            if(emailExiste(emailAtual)){
                System.out.println("Já existe um cadastro com esse email");
            }else if(!(emailAtual.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))){
                System.out.println("formato de email inválido");
            }else{
                em = 1;
            }  
        }

        String senhaAtual = null;
        int se = 0;
        while(se == 0){
            System.out.println("Insira sua senha");
             senhaAtual = sc.nextLine();
            if(!(senhaAtual.matches("^(?=.*[a-zA-Z])(?=.*\\d)\\S{8,}$"))){
                System.out.println("formato de senha  inválido. \n\n a senha deve: \n ter no minimo 8 caracteres \n ter no minimo um numero \n ter no minimo uma letra \n não conter espaços ");
            }else{
                se = 1;
            }  
        }

        
        Random random = new Random();
        int idAtual;
        int ida = 0;
         do {
        idAtual = random.nextInt(100000) + 1;
        ida = 1;

        for (Entidade e : cadastroUsuarios) {
            if (e.getId() == idAtual) {
                ida = 0;
                break;
            }
        }

    } while (ida == 0);

        
        //  = codigo que compara com todos os outros ids do cadastro e cria um aleatório

        Entidade novoCliente = new Cliente(idAtual, nomeAtual, senhaAtual, emailAtual );
        
        cadastroUsuarios.add(novoCliente);


        }

        SistemaAutenticacao(ArrayList<Entidade> c){
            this.cadastroUsuarios = c;
        }



        
}
