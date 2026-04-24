import java.util.*;

public class quarto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int litros;

        System.out.println("qual o tamanho do tanque(em litros)? ");
        litros = sc.nextInt();

        System.out.println("o total de insumo a gastar é: "+(litros*0.025));

    }
}
