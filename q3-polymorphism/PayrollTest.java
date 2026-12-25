// Senanu Yao Folikumah
// 22490587
// Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee baaba = new Employee("Baaba", "34689", 4000);
        HourlyEmployee silas = new HourlyEmployee("Silas", "22345", 50, 170);
        CommissionEmployee hannah = new CommissionEmployee("Hannah", "12467", 4000, 23455, 0.20);
        Intern sam = new Intern("Sam", "23455");

        Employee[] employees = {baaba, silas, hannah, sam};

        for (Employee employee: employees) {
            System.out.println(employee);
        }

        System.out.println();

        System.out.println("Total Payroll: " + Payroll.totalPayroll(employees));
        System.out.println("Regular bonus for Silas: " + Payroll.calculateBonus(silas));
        System.out.println("12% bonus for Silas: " + Payroll.calculateBonus(silas, 12));

        for (Employee employee: employees) {
            System.out.println(Payroll.describe(employee));
        }
    }
}