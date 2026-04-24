import java.util.*;

public class decimasegunda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i;
        double[] phs = new double[10];
        double ph, media, soma;

        ph = phs.length;

        for(i = 0; i< phs.length; i++){
            System.out.println("Qual o ph?");
            phs[i] = sc.nextDouble();
        }

        soma = 0;

        for(i = 0; i< phs.length; i++){
            soma += phs[i];
        }

        media = soma/phs.length;

        for(i = 0; i< phs.length; i++){
            if(ph < 6.5 || ph > 7.5){
                System.out.println("fora do periodo estipulado!");
            }else{
                System.out.println("dentro do periodo estipulado!");
            }
        }

        System.out.println("A media dos ph's é: "+ media);


    }
}
