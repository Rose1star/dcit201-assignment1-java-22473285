import java.util.ArrayList;

public class NotificationService {
    private java.util.ArrayList<Notification>notifications;
    public NotificationService() {
        notifications = new java.util.ArrayList<>();
    }
    public void add(Notification notification) {
        notifications.add(notification);
    }

    public double sendAll(){
        double totalCost = 0.0;
        for (Notification notification : notifications) {
            System.out.println( notification.send());

            if(notification.isValidRecipient()){
                totalCost += notification.getCost();
            }
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime){
        for (Notification notification : notifications) {
            if( notification instanceof Schedulable && notification.isValidRecipient()){
                Schedulable schedulable = (Schedulable) notification;
                System.out.println(schedulable.schedule(dateTime));
            }
        }

    }

}
