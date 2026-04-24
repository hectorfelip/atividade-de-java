import java.util.*;


public class decimosexto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int i,temp,ident;
        double pesado, leve, soma, media;
        pesado = soma= media = leve = temp  = 0;

        double[] peso = new double[4];
        double[] id = new double[4];

        for(i = 0; i < id.length; i++){
            System.out.println("Qual o peso da carga? ");
            peso[i] = sc.nextDouble();
            

            if(peso[i] > 1000){
                System.out.println("Pesada");
            }else{
                System.out.println("leve");
            }

            System.out.println("Qual o id da carga? ");
            id[i] = sc.nextDouble();
            
        }

        // soma de cargas e calculo de média
        for(i = 0; i < id.length; i++){
            soma += peso[i];
            media = soma/peso.length;
        }

        System.out.println("A soma de todas as cargas é: " + soma);
        System.out.println("A média de todas as cargas é: " + media);

        // carga mais pesada
        for(i = 0; i < peso.length; i++){
            if(i+1 > 3){
                
                break;
            }
            if(peso[i] > peso[i+1]){
                pesado = peso[i];
                
            }else{
                pesado = peso[i+1];
            }
            
        }

        // carga mais leve
        for(i = 3; i >= 0; i--){
            if(i-1 < 0){
                break;
            }
            if(peso[i] < peso[i-1]){
                leve = peso[i];
            }else{
                leve = peso[i-1];
            }
            
        }

        System.out.println("a carga mais pesada é: "+pesado);
        System.out.println("a carga mais leve é: "+leve);

        // Busca de carga por id
        do {
            
            System.out.println("Insira o ID da carga: (para sair digite \"0\"!) ");
            ident = sc.nextInt();
            

            for(i = 0; i < id.length; i++){
                temp = i;

                if(id[i] == ident){
                    break;
                }else if (ident == 0) {
                    System.out.println("saindo...");
                    return;
                }

            }

            System.out.println("A carga que você procura é essa: " + peso[temp]);

        } while (true);

    }
}
