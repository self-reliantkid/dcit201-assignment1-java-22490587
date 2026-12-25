// Senanu Yao Folikumah
// 22490587
// Question 4: Abstraction

public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        if (super.getRecipient().startsWith("tok_") && super.getRecipient().length() >= 12) {
            return true;
        }
        return false;
    }

    @Override
    public double getCost() {
        return 0;
    }
}
