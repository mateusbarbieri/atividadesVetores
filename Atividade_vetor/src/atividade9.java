import java.util.Scanner;
public class atividade9 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            String[] modelos = new String[5];
            double[] consumo = new double[5];

            // Leitura dos modelos
            System.out.println("Digite os modelos dos 5 carros:");
            for (int i = 0; i < modelos.length; i++) {
                System.out.print("Carro " + (i + 1) + ": ");
                modelos[i] = scanner.nextLine();
            }

            // Leitura do consumo (km/l)
            System.out.println("\nDigite o consumo (km por litro) de cada carro:");
            for (int i = 0; i < consumo.length; i++) {
                System.out.print(modelos[i] + ": ");
                consumo[i] = scanner.nextDouble();
            }

            // a) Encontrar o carro mais econômico
            int indiceMaisEconomico = 0;
            for (int i = 1; i < consumo.length; i++) {
                if (consumo[i] > consumo[indiceMaisEconomico]) {
                    indiceMaisEconomico = i;
                }
            }

            System.out.println("\nO carro mais econômico é: " + modelos[indiceMaisEconomico] +
                    " (" + consumo[indiceMaisEconomico] + " km/l)");

            // b) Calcular litros gastos para percorrer 1000 km
            System.out.println("\nLitros necessários para percorrer 1000 km:");
            for (int i = 0; i < modelos.length; i++) {
                double litros = 1000.0 / consumo[i];
                System.out.println(modelos[i] + " consome " + litros + " litros.");
            }

            scanner.close();
        }
    }

