package application;

import entities.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Product product = new Product();
        List<Product> list = new ArrayList<>();

        System.out.print("Quantos produtos você irá cadastrar?");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Produto #" + (i + 1));
            System.out.print("Nome: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Preço: ");
            Double price = sc.nextDouble();

            product = new Product(name, price);
            list.add(product);
        }

        System.out.print("Informe um produto para adicionar desconto: ");
        sc.nextLine();
        String productwDiscount = sc.nextLine();
        Product prod = hasProduct(list, productwDiscount);
        if (prod != null) {
            System.out.print("Entre com a porcentagem de desconto: ");
            double pct = sc.nextDouble();
            prod.discount(pct);
        }
        else {
            System.out.println("Esse produto não existe!");
        }

        for (Product produtos : list) {
            System.out.println(produtos);
        }

        sc.close();

    }
    public static Product hasProduct(List<Product> list, String productwDiscount) {
        return list.stream()
                .filter(x -> Objects.equals(x.getName(), productwDiscount))
                .findFirst()
                .orElse(null);
    }
}
