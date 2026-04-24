import java.util.*;

public class oitavo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salario,temp;

        System.out.println("Insira o tempo trabalhado!(em anos)");
        temp = sc.nextDouble();
        System.out.println("Qual o salario do funcionario? ");
        salario = sc.nextDouble();

        if(temp > 5){
            salario += salario*0.2;
        }else if(temp > 2 && temp <5){
            salario += salario*0.1;
        }

        System.out.println("o salario final é: "+salario);

    }
}
