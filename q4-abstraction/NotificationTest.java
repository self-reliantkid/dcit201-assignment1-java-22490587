// Senanu Yao Folikumah
// 22490587
// Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        SmsNotification smsClient = new SmsNotification("0246778991", "Hello");
        EmailNotification emailClient = new EmailNotification("del@gmail.com", "Glad to reach you");
        PushNotification pushClient = new PushNotification("tok_234678954", "This is a test push notification");
        EmailNotification invalidClient = new EmailNotification("12", "This is invalid");

        SmsNotification testAlert = new SmsNotification("0256793891", "Write an abstract class Notification with private final recipient and message fields, a constructor and getters. Declare the abstract methods String getChannel(), boolean isValidRecipient() and double getCost().\n" +
                "    2. In Notification, write public final String send(). If the recipient is invalid, it returns a failure message. Otherwise it returns the channel, the recipient, the first 30 characters of the message (followed by ... if the message is longer) and the cost.\n" +
                "    3. Write an interface Schedulable with the method String schedule(String dateTime).\n" +
                "    4. SmsNotification extends Notification and implements Schedulable. A valid recipient is 10 digits starting with 0. The cost is GHS 0.05 for every 160 characters or part of 160.\n" +
                "    5. EmailNotification extends Notification and implements Schedulable. A valid address contains an @ with a . somewhere after it. Email is free.\n" +
                "    6. PushNotification extends Notification but is not Schedulable. A valid device token starts with tok_ and is at least 12 characters long. Push notifications are free.\n" +
                "    7. Write a class NotificationService that keeps a List<Notification> and has add(), sendAll() (prints each result and returns the total cost of the valid notifications), and scheduleAll(String dateTime) (schedules only the valid notifications that are Schedulable).");

        NotificationService myService = new NotificationService();

        myService.add(smsClient);
        myService.add(emailClient);
        myService.add(pushClient);
        myService.add(invalidClient);
        myService.add(testAlert);

        System.out.println("Total cost: " + myService.sendAll());
        myService.scheduleAll("25/12/2026 23:03");
    }
}
