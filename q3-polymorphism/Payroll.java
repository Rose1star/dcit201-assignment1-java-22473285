public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;

    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 10 / 100;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;

    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours";
        }
        if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold GHS " + c.getSalesTotal() + " sold ";
        } else {
            return e.getName() + " fixed amount";
        }
    }

}


