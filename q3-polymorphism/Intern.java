public class Intern extends Employee {

    public Intern(String name, int  staffId, double monthlySalary) {
        super(name, staffId, 1200 );

    }
    @Override
     public String getRole() {
        return "Intern";
     }


}
