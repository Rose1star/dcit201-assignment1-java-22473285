//  q4. Testcase
//  Adzika Rose Afi- 22473285
public class NotificationTest {
     static void main(String[] args) {
        NotificationService service = new NotificationService();

        Notification sms = new SmsNotification(
                "0505687924", "Your lecture starts at 7:30 AM tomorrow."
        );
        String longMessage = "Dear University of Ghana community, kindly take note of the following: "+ " " +
                " There will be cleaning up of the Balme library on Tuesday from 8:00 AM to 3:00PM "+
                " Sorry for any inconvenience this might cause.";
        Notification longSms = new SmsNotification("0505687924", longMessage);

        Notification email =new EmailNotification("bvnornenyo@gmail.com", "Your examination timetable is available");
        Notification push = new PushNotification( "tok_56879204", "You have a new announcement! ");
        Notification invalidSms = new SmsNotification("0505682", longMessage +" Oops! This has an invalid Number. ");

        service.add(sms);
        service.add(longSms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);

        System.out.println("SENDING NOTIFICATIONS");

        double totalCost = service.sendAll();
        System.out.println("\n Total Cost: GHS " + String.format("%.2f",totalCost));

        System.out.println("\n SCHEDULING NOTIFICATIONS ");
        service.scheduleAll("2027-07-13 03:00");
    }
}
