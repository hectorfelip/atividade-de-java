import java.util.*;

public class decimoquinto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int i;
        double[] vetor = new double[10];
        double[] vetor2 = new double[10];
        double vt;
        vt = vetor.length;

        for(i = 0; i< vt; i++ ){
            System.out.println("insira um tempo de audiencia(em horas): ");
            vetor[i] = sc.nextInt();
        }

        for(i = 0; i< vt; i++){
            vetor2[i] = vetor[i] + 0.5;
            System.out.print(vetor2[i]);
        }

    }
}
