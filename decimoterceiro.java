import java.util.*;

public class decimoterceiro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vetor = new int[8];

        int i, vt;
        vt = vetor.length;

        for(i = 0; i< vt; i++ ){
            System.out.println("insira um número inteiro!");
            vetor[i] = sc.nextInt();
        }

        for(i = 0; i< vt; i++ ){
            if(vetor[i] > 0){
                vetor[i] = 1;
            }else{
                vetor[i] = 0;
            }

            System.out.print(vetor[i] + " , ");
        }

        

    }
}
