public class Taxi extends Vehicle{
private boolean airConditioned;

public Taxi(String reg, double baseFare, boolean airConditioned){
    super(reg,4,baseFare);
    this.airConditioned = airConditioned;
}
@Override
    public double calculateFare(double km){
    double fare = super.calculateFare(km);
    if (airConditioned){
        return fare + ( fare * 0.20);
    }
    else{
    return fare;
    }
}

@Override
    public String getDetails(){
    if (airConditioned) {
        return super.getDetails() + " |Air Conditioned: Yes" ;
    }
    else{
        return super.getDetails() + " |Air Conditioned: No";
        }
    }


    @Override
    public final String getRegistrationNumber(){
        return super.getRegistrationNumber();
    }
}


}
