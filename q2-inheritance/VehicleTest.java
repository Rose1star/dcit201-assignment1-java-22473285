public class VehicleTest {
    public static void main(String[] args) {

        Vehicle[] vehicleTypes = {
                new Trotro("GE-1245-23", 15, 20, " Kaneshie - Dansoman"),
                new Taxi("TF-2378-20",20, false ),
                new IntercityBus("GE-7903-26", 35, 20, "Honda"),
                new VipBus("ZR-5789-27",100, 20, "Tesla", true),
        };

        printDetails(vehicleTypes);
    }
    public static void printDetails(Vehicle[] vehicles){
        for (Vehicle vehicle : vehicles ){
        System.out.println(vehicle.getDetails());
        System.out.println("Fare for 20km - GHS" + vehicle.calculateFare(20) + "\n");
    }



}
}
