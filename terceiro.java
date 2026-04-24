import java.util.*;

public class terceiro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int dist;
        
        System.out.println("Qual a distância a ser percorrida (em km)? ");
        dist = sc.nextInt();

        System.out.println("O preço final será de: "+((dist*5)+1200));


    }
}
