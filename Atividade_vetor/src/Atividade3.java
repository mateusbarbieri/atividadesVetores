public class Atividade3 {
    public static void main(String[] args) {

        int[] vetor = {5, 10};

        System.out.println("O primeiro vetor é: " + vetor[0]);
        System.out.println("O segundo vetor é: " + vetor[1]);

        int auxiliar = vetor[0];

        vetor[0] = vetor[1];
        vetor[1] = auxiliar;

        System.out.println("O primeiro vetor é: " + vetor[0]);
        System.out.println("O segundo vetor é: " + vetor[1]);
    }
}
