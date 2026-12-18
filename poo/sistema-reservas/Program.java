package application;

import entities.Reserva;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número do seu quarto: ");
        int numeroQuarto = sc.nextInt();

        System.out.print("Digite seu nome: ");
        sc.nextLine();
        String nomeHospede = sc.nextLine();

        System.out.print("Quantos dias terá sua reserva? ");
        int diasReserva = sc.nextInt();

        Reserva reserva = new Reserva(numeroQuarto, nomeHospede, diasReserva);

        System.out.println(reserva);

        System.out.println("Gostaria de estender sua estadia? (s/n)");
        char respExtensao = sc.next().charAt(0);

        if (respExtensao == 's') {
            System.out.println("Quantos dias a mais você irá ficar? ");
            int diasExtras = sc.nextInt();
            while (diasExtras <= 0) {
                System.out.println("Digite um número válido de dias!");
                diasExtras = sc.nextInt();
            }
            reserva.extensaoReserva(diasExtras);
            System.out.println("Dados atualizados:");
            System.out.println(reserva);

        }

        System.out.println("Gostaria de cancelar sua estadia? (s/n)");
        char respCancelamento = sc.next().charAt(0);

        if (respCancelamento == 's') {
            reserva.cancelReservation();
            System.out.println("Dados da reserva cancelada:");
            System.out.println(reserva);
        }
        else {
            System.out.println();
            System.out.println("Boa estadia!");
        }

        sc.close();
    }
}