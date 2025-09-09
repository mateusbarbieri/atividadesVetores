import java.util.Scanner;
public class Atividade8{
    public static void main(String[] args){

                Scanner scanner = new Scanner(System.in);

                // Declarando os vetores
                int[] A = new int[8];
                int[] B = new int[8];

                // Lendo os elementos de A
                System.out.println("Digite 8 números inteiros:");
                for (int i = 0; i < A.length; i++) {
                    System.out.print("A[" + i + "]: ");
                    A[i] = scanner.nextInt();
                }

                // Construindo o vetor B (cada elemento de A * 3)
                for (int i = 0; i < A.length; i++) {
                    B[i] = A[i] * 3;
                }

                // Exibindo os elementos de B
                System.out.println("\nElementos do vetor B (A[i] * 3):");
                for (int i = 0; i < B.length; i++) {
                    System.out.println("B[" + i + "] = " + B[i]);
                }

                scanner.close();
            }
        }



