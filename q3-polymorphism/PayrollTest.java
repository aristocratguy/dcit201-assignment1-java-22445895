// Name: Umar Mohammed Amin | Student ID: 22445895 | Question: 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Esi Boateng", "S001", 5000.00),
            new HourlyEmployee("Kofi Mensah", "H002", 25.00, 170.0),
            new CommissionEmployee("Akua Owusu", "C003", 3000.00, 20000.00, 0.05),
            new Intern("Yaw Addo", "I004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
