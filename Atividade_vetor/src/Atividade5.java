import java.util.Scanner;

public class Atividade5 {
    public static void main(String[] args) {

        String [] nomes = new String[3];                 //vetores dos nomes
        Scanner input = new Scanner(System.in);          //scanner que le os nomes

        for(int i = 0; i < nomes.length; i++) {          //linha que salva os nomes escritos nos vetores
            System.out.println("Digite algum nome: ");   // linha para escrever os nomes
            nomes[i] = input.nextLine();                 //linha que faz poder digitar
        }

        System.out.println("nomes que voçê digitou:");   //linha que exibe os nomes que voce digitou
        for(int i = 0; i < nomes.length; i++) {          //n sei
            System.out.println(nomes[i]);                // linha que puxa os nomes dos vetores
        }
        input.close();
    }
}
