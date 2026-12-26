public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Bernard", 22, 45000 ),
                new HourlyEmployee("Eugenia Sarfo", 22278459, 10,200),
                new CommissionEmployee("Adzika Rose", 22473285, 1000, 20000, 0.05),
                new Intern("Yvonne Adams", 11856902),
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println("\nTotal payroll: GHS " + Payroll.totalPayroll(staff));
        System.out.println("\n10% bonus: GHS " + Payroll.calculateBonus(staff[1]));
        System.out.println("20% bonus: GHS " + Payroll.calculateBonus(staff[1], 20) + "\n");


        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));}

    }
}
