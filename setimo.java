import java.util.*;

public class setimo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double temp;
        String cartaoo, chavee;
        boolean cartao, chave;

        System.out.println("Qual a temperatura do individuo? ");
        temp = sc.nextDouble();

        System.out.println("Possui cartão de acesso? ");
        cartaoo =sc.nextLine();
        System.out.println("Possui chave mestra? ");
        chavee = sc.nextLine();

        if(cartaoo.equals("sim")||cartaoo.equals("Sim")){
            cartao = true;
        }else{
            cartao = false;
        }
        if(chavee.equals("sim") || chavee.equals("Sim")){
            chave =true;
        }else{
            chave= false;
        }

        if(temp < 37.5 && cartao == true || chave == true ){
            System.out.println("Acesso liberado!");
        }else{
            System.out.println("Acesso negado!");
        }

    }
}
