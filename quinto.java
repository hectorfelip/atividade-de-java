import java.util.*;

public class quinto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double valor;

        System.out.println("Defina o valor gasto: ");
        valor = sc.nextDouble();

        if(valor > 500){
            double temp;
            temp = valor * 0.1;
            valor -= temp;
        }else{
            double temp;
            temp = valor * 0.05;
            valor -= temp;
        }

        System.out.println("valor a pagar: "+ valor);


    }
}
