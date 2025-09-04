package payroll;

public class PayrollManager {
    private Employee[] employees;
    private int count;

    public PayrollManager(int size) {
        employees = new Employee[size];
        count = 0;
    }

    public void addEmployee(Employee e) {
        if (count < employees.length) {
            employees[count++] = e;
        }
    }

    public void generateReport() {
        System.out.println("\n--- Payroll Report ---");
        double total = 0;
        double highest = 0;
        String highestName = "";

        for (int i = 0; i < count; i++) {
            Employee e = employees[i];
            double salary = e.calculateSalary();
            total += salary;

            if (salary > highest) {
                highest = salary;
                highestName = e.getName();
            }

            System.out.println("ID: " + e.getId() +
                               " | Name: " + e.getName() +
                               " | Salary: " + salary);
        }

        System.out.println("-----------------------");
        System.out.println("Total Payroll: " + total);
        System.out.println("Average Salary: " + (total / count));
        System.out.println("Highest Paid: " + highestName + " (" + highest + ")");
    }
}
