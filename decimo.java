import java.util.*;

public class decimo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int stamina;

        stamina = 100;

        while(true){
            String acao;
            int custo;

            System.out.println("qual a ação a se realizar? ");
            acao = sc.nextLine();
            System.out.println("Qual o custo de estamina? ");
            custo = sc.nextInt();

            System.out.println("sua ação foi: "+acao+" e custou: "+custo+" de estamina!");

            stamina -= custo;

            if(custo > stamina){
                System.out.println("ação impossivel de ser realizada!");

            }

            if(stamina <= 0){
                break;
            }
        }

    }
}
