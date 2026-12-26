public class EmailNotification extends Notification implements  Schedulable{
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }
    @Override
    public String getChannel() {
        return "Email";

    }
    @Override
    public boolean isValidRecipient() {
        String email = getRecipient();
        if (email == null) {
            return false;
        } else {
            int atPosition = email.indexOf("@");
            return atPosition > 0 && email.indexOf('.', atPosition + 1) > atPosition + 1;

        }
    }

    @Override
    public double getCost() {
        return  0.0;
    }

    @Override
    public String schedule(String dateTime) {
        if(!isValidRecipient()){
            return "Cannot schedule Email: Invalid recipient";
        }
        return " Email scheduled for " + dateTime + " to " + getRecipient();

    }
}
