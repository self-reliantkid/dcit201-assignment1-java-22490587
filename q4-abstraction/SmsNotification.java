// Senanu Yao Folikumah
// 22490587
// Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public boolean isValidRecipient() {
        if (super.getRecipient().length() == 10 && super.getRecipient().startsWith("0") && super.getRecipient().matches("[0-9]{10}")) {
            return true;
        }
        return false;
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public double getCost() {
        return Math.ceil(super.getMessage().length() / 160.00) * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + super.getRecipient() + " scheduled for " + dateTime;
    }
}