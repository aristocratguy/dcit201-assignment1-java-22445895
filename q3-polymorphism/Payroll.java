// Name: Umar Mohammed Amin | Student ID: 22445895 | Question: 3

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee employee : staff) {
            total += employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10.0);
    }

    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee employee) {
        if (employee instanceof HourlyEmployee hourlyEmployee) {
            return employee.getName() + " worked " + hourlyEmployee.getHoursWorked() + " hours.";
        }
        if (employee instanceof CommissionEmployee commissionEmployee) {
            return employee.getName() + " sold GHS "
                    + String.format("%.2f", commissionEmployee.getSalesTotal()) + ".";
        }
        return employee.getName() + " is on a fixed amount.";
    }
}
