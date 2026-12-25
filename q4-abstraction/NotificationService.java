// Senanu Yao Folikumah
// 22490587
// Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notify = new ArrayList<>();

    public void add(Notification n) {
        notify.add(n);
    }

    public double sendAll() {
        double totalCost = 0;
        for (Notification notif: notify) {
            System.out.println(notif.send());
            if (notif.isValidRecipient()) {
                totalCost += notif.getCost();
            }
            System.out.println();
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notif: notify) {
            if (notif.isValidRecipient() && notif instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}