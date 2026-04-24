import java.util.*;

public class sexto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double precao;

        System.out.println("Qual a preção da agua? ");
        precao = sc.nextDouble();

        if(precao < 10){
            System.out.println("preção baixa!");
        }else if(precao > 10 && precao<30){
            System.out.println("preção estavel!");
        }else{
            System.out.println("preção perigosa!");
        }


    }
}
