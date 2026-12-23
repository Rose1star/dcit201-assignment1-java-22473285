public class Trotro extends Vehicle {

    private String route;

    public Trotro(String RegistrationNumber, int capacity, double baseFare, String route) {
        this.route = route;
        super(RegistrationNumber, capacity, baseFare);

    }

    @Override
    public double
    calculateFare(double km){
        return baseFare + 0.80 * km;
    }
    @Override
    public String getDetails() {
        return super.getDetails() + " | Route" + route;
    }

}

