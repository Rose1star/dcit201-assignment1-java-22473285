public class Vehicle  {
    public final String registrationNumber;
        private final int capacity;
        protected double baseFare;
        public static final double RATE_PER_KM = 1.50;

        public Vehicle(String RegistrationNumber, int capacity, double baseFare) {
            this.registrationNumber = RegistrationNumber;
            this.capacity = capacity;
            this.baseFare = baseFare;
        }

        public final String getRegistrationNumber() {
            return registrationNumber;
        }

        public void getCapacity() {
        }

        public double calculateFare(double km) {
            return baseFare * capacity + RATE_PER_KM;
        }

        public String getDetails() {
            return "Reg: " + registrationNumber + "| Capacity: " + capacity + "." ;


        }
    }

