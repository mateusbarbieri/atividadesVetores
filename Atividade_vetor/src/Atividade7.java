import java.util.Scanner;

public class Atividade7 {
    public static void main(String[] args) {

        String[] nomes = new String[15];
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < 15; i++) {
            System.out.print("digite algum nome: ");
            nomes[i] = input.nextLine();
        }

        System.out.println("Lista de nomes que foi escrita: ");
        for (int i = 14; i >= 0; i--) {     //linha que inverte  ordem da lista
            System.out.println(nomes[i]);
            }

        input.close();

        }
    }

