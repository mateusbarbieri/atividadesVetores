import java.util.Scanner;

public class Atividade6 {
    public static void main(String[] args) {

        int[] numeros = new int[10];
        Scanner input = new Scanner(System.in);

        for (int i =0; i<10; i++){
            System.out.println("digite um valor: ");
            numeros[i] = input.nextInt();
        }
        System.out.println("Numeros pares que foram digitados: ");
        for (int i =0; i<10; i++){
            if (numeros[i]%2==0){                    // confere se é par
                System.out.println(numeros[i]);      //exibe os numeros pares
            }
        }
        input.close();
    }
}
