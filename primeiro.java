import java.util.*;

public class primeiro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double valor, taxa;
        
        System.out.println("Defina o valor a ser investido: ");
        valor = sc.nextDouble();

        taxa = valor * 0.005;

        System.out.println("Essa é a taxa paga: "+taxa);
        System.out.println("Esse é o valor liquido do investimento: "+ (valor+ taxa));


    }
}
