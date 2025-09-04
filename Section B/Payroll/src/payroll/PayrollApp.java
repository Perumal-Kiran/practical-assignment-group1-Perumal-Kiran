package payroll;

import java.util.Scanner;

public class PayrollApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PayrollManager manager = new PayrollManager(10);

        System.out.println("Enter number of employees:");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i+1) + ":");
            System.out.println("1. Full-time  2. Part-time");
            int type = sc.nextInt();

            System.out.println("Enter ID:");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Name:");
            String name = sc.nextLine();

            if (type == 1) {
                System.out.println("Enter Basic Salary:");
                double basic = sc.nextDouble();
                System.out.println("Enter Bonus:");
                double bonus = sc.nextDouble();
                manager.addEmployee(new FullTimeEmployee(id, name, basic, bonus));
            } else {
                System.out.println("Enter Hourly Rate:");
                double rate = sc.nextDouble();
                System.out.println("Enter Hours Worked:");
                int hours = sc.nextInt();
                manager.addEmployee(new PartTimeEmployee(id, name, rate, hours));
            }
        }

        manager.generateReport();
        sc.close();
    }
}
