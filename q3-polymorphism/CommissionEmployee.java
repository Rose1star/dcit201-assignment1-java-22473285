public class CommissionEmployee extends Employee {
    double baseSalary;
    double salesTotal;
    double commissionRate;



    public CommissionEmployee(String name, int staffId, double baseSalary, double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.baseSalary = baseSalary;
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

@Override
 public double calculatePay( ){
       return super.calculatePay() + salesTotal * commissionRate;
}

@Override
    public String getRole(){
        return "Commission";
    }

}
