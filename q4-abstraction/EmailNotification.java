// Senanu Yao Folikumah
// 22490587
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable{
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public boolean isValidRecipient() {
        int at = super.getRecipient().indexOf("@");
        if (at == -1) {
            return false;
        }

        if (super.getRecipient().substring(at).contains(".")) {
            return true;
        }
        return false;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + super.getRecipient() + " scheduled for " + dateTime;
    }
}
