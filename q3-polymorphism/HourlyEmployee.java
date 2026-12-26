public class HourlyEmployee extends Employee{
    double hourlyRate;
    int hoursWorked;

    public HourlyEmployee(String name, int  staffId, double hourlyRate, int hoursWorked){
       super(name,staffId, 0);
       this.hourlyRate = hourlyRate;
       this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

   @Override
 public double calculatePay() {
    if (hoursWorked <= 160) {
        return hourlyRate * hoursWorked;
    } else {
        return hourlyRate * 160 + (hoursWorked - 160) * 1.5 * hourlyRate;
    }



   }


 @Override
  public String getRole(){
    return "Hourly";
 }

}



