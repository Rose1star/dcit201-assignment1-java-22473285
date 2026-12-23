public class IntercityBus extends Vehicle{
String company;

public IntercityBus(String RegistrationNumber, int capacity, double baseFare, String company){
    this.company = company;
    super(RegistrationNumber,capacity,baseFare);
}

public String getCompany(){
    return company;
}


@Override
 public String getDetails(){
  return super.getDetails() + " | Company: " + company;
}

}
