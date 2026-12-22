public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

        public MoMoWallet(String ownerName, String phoneNumber, String pin){
            if (!phoneNumber.matches("0\\d{9}")) {
                throw new IllegalArgumentException("Invalid phone number; start with a 0 and must be 10.");
            }
            if (!pin.matches("\\d{4}")){
                throw new IllegalArgumentException("Invalid pin; it not exactly 4 digits.");
            }
            this.ownerName = ownerName;
            this.phoneNumber = phoneNumber;
            this.pin = pin;
            balance = 0.0;

            }
        public boolean deposit(double amount){
            if (amount <= 0){
                return false;
            }
            this.balance += amount;
            transactionCount++;
            return true;

        }
       public boolean withdraw(double amount, String pin) {
           if (!this.pin.equals(pin)) {
               return false;
           }
           if (amount <= 0) {
               return false;
           }
           if (amount > balance) {
               return false;
           }
           if (withdrawnToday + amount > DAILY_LIMIT) {
               return false;
           }
           balance -= amount;
           withdrawnToday += amount;
           transactionCount++;
           return true;
        }

        public boolean transfer(MoMoWallet to, double amount, String pin){
           if ( to == null     ||    to == this){
               return false;
           }
           if(!withdraw(amount, pin)){
               return false;
            }
           to.withdraw(amount, pin);
           return true;
        }

        public boolean changePin(String oldPin, String newPin) {
            if (newPin == null || oldPin == null) {
                return false;
            }
            if (!pin.equals(oldPin)) {
                return false;
            }
            if (!newPin.matches("\\d{4}")) {
                return false;
            }
            this.pin = newPin;
            return true;
        }



        public String getOwnerName() {
            return ownerName;
        }
        public String getPhoneNumber() {
            return phoneNumber;
        }
        public double getBalance() {
            return balance;
        }
        public int getTransactionCount() {
            return transactionCount;
        }
        public String getMaskedPhone(){
            return phoneNumber.replaceAll("(\\d{3})\\d{4}(\\d{3})" , "$1****$2" );
        }

       @Override
       public String toString(){
            return String.format( "%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance );
       }


        }
