package application;

import entities.Rent;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos quartos você irá alugar?");
        int n = sc.nextInt();

        Rent[] vect = new Rent[10];

        for (int i = 0; i < n; i++) {
            System.out.printf("Alguel #%d:\n", i + 1);
            sc.nextLine();
            System.out.print("Nome: ");
            String name = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Quarto: ");
            int room = sc.nextInt();
            System.out.println();

            vect[room] = new Rent(name, email, room);
        }

        System.out.println();
        System.out.println("Quartos ocupados:");

        for (int i = 0; i < 10; i++) {
            if (vect [i] != null) {
                System.out.printf("%d: %s, %s%n", vect[i].getRoom(), vect[i].getName(), vect[i].getEmail());
            }
        }

        sc.close();
    }
}