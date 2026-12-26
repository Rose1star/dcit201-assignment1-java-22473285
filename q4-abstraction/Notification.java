public abstract class Notification {
    private final String recipient;
    private final String message;


    protected Notification(final String recipient, final String message) {
        this.recipient = recipient;
        this.message = message;

    }

    public String getMessage() {
        return message;
    }

    public String getRecipient() {
        return recipient;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "Failed: Invalid recipient " + getRecipient();
        } else {
            String preview = message.length() > 30
                    ? message.substring(0, 30) + "..." : message;
            return getChannel()+ " to "+ getRecipient()+  ": " + preview + "(GHS " + getCost()+ "). ";
        }
    }




}
