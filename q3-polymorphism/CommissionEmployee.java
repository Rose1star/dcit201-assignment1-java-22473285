public class CommissionEmployee extends Employee {
    double baseSalary;
    int totalSales;
    double commissionRate;
    double salesTotal;


    public CommissionEmployee(String name, int staffId, double monthlySalary, double baseSalary, int totalSales, double commissionRate) {
        super(name, staffId, monthlySalary);
        this.baseSalary = baseSalary;
        this.totalSales = totalSales;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

@Override
 public double calculatePay( ){
       return super.calculatePay() + totalSales * commissionRate;
}

@Override
    public String getRole(){
        return "Commission";
    }

}
