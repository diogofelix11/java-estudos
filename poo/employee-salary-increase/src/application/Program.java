package application;

import entities.Employee;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Employee> employees = new ArrayList<>();

        System.out.print("How many employees will be registered? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println();
            System.out.println("Employee #" + (i + 1) + ":");
            System.out.print("Id: ");
            Integer id = sc.nextInt();

            while (hasId(employees, id)) {
                System.out.println("Id already taken! Try again ");
                id = sc.nextInt();
            }

            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Salary: ");
            Double salary = sc.nextDouble();

            Employee emp = new Employee(id, name, salary);

            employees.add(emp);
        }
        System.out.println();
        System.out.print("Enter the employee id that will have salary increase: ");
        int idSalary = sc.nextInt();

        Employee emp = employees.stream().filter(x -> x.getId() == idSalary).findFirst().orElse(null);

        if (emp == null) {
            System.out.println("This id does not exist!");
        } else {
            System.out.print("Enter the percentage: ");
            double percentage = sc.nextDouble();
            emp.increaseSalary(percentage);
        }

        char resp;
        do {
            System.out.println("Do you want do increase another employee's salary? (y/n)");
            resp = Character.toLowerCase(sc.next().charAt(0));
            if (resp == 'y') {
                System.out.print("Enter the id of this employee: ");
                int newIdSalary = sc.nextInt();
                emp = employees.stream().filter(x -> x.getId() == newIdSalary).findFirst().orElse(null);
                if (emp != null) {
                    System.out.print("Enter the percentage: ");
                    double percentage = sc.nextDouble();
                    emp.increaseSalary(percentage);
                } else {
                    System.out.println("This id does not exist!");
                }
            }
        } while (resp == 'y');

        System.out.println();
        System.out.println("List of employees: ");
        for (Employee e : employees) {
            System.out.println(e);
        }

        sc.close();

    }

    public static boolean hasId(List<Employee> employees, int id) {
        Employee emp = employees.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
        return emp != null;
    }
}
