import java.util.*;

public class decimoprimeiro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i;
        i = 0;
        String[] vagas = new String[50];
        String resposta;

        do { 
            System.out.println("Qual a placa do veículo? (Ou digite \"Fim\" para sair!) ");
            resposta = sc.nextLine();

            if( i >= 51){
                System.out.println("limite de vagas atingido");
                break;
            }
            

            vagas[i] = resposta;

            if(vagas[i].equals("Fim")){
                vagas[i] = null;
            }
            i++;

        } while (!resposta.equals("Fim"));

        for(i=0; i < vagas.length ; i++){
            if(vagas[i] == null){
                break;
            }
            
            System.out.println(vagas[i]);
            
        }

    }
}
