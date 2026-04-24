import java.util.*;

public class segundo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double rack,energia;

        System.out.println("quantos racks? ");
        rack = sc.nextDouble();
        System.out.println("Insira o valor do KW/h: ");
        energia = sc.nextDouble();

        System.out.println("o custo em 24 horas é de: "+ ((rack*energia)*24));

    }
}
