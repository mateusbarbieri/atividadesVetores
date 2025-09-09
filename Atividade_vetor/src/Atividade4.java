import java.util.Scanner;

public class Atividade4 {
    public static void main(String[] args) {

        int[] numeros =  new int[3];
        Scanner entrada = new Scanner(System.in);
        int soma = 0;

        for (int i = 0; i <3; i++) {
            System.out.println("Digite um numero: ");
            numeros[i] = entrada.nextInt();
            soma += numeros[i];
        }

        System.out.println("Você digitou: ");
        for (int i = 0; i < 3; i++) {
            System.out.println(numeros[i]);
        }

        double media  = soma / 3.0;
        System.out.println("A media é: " + media);

        entrada.close();

    }
}
