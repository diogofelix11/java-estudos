package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos números você vai digitar? ");
        int n = sc.nextInt();

        String[] nomes = new String[n];
        int[] idades = new int[n];
        double[] alturas = new double[n];

        double somaAlturas = 0;

        for (int i = 0; i < n; i++) {
            System.out.printf("Dados da %da pessoa", i + 1);
            System.out.println();
            System.out.print("Nome: ");
            sc.nextLine();
            nomes[i] = sc.nextLine();
            System.out.print("Idade: ");
            idades[i] = sc.nextInt();
            System.out.print("Altura: ");
            alturas[i] = sc.nextDouble();

            somaAlturas += alturas[i];
        }

        double avg = somaAlturas / n;

        System.out.printf("Altura média: %.2f%n", avg);

        int contadorMenores = 0;

        for (int i = 0; i < idades.length; i++) {
            if (idades[i] < 16) {
                contadorMenores++;
            }
        }

        double pctMenores = ((double) contadorMenores / n) * 100;
        System.out.printf("Pessoas com menos de 16 anos: %.1f%%\n", pctMenores);


        for (int i = 0; i < idades.length; i++) {
            if (idades[i] < 16) {
                System.out.printf("%s\n", nomes[i]);
            }
        }


        sc.close();
    }
}