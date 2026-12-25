// Senanu Yao Folikumah
// 22490587
// Question 4: Abstraction

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return this.recipient;
    }

    public String getMessage() {
        return this.message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();



    public final String send() {
        if (!isValidRecipient()) {
            return "Couldn't send message";
        }

        String preview = getMessage();
        if (preview.length() > 30) {
            preview = preview.substring(0, 30) + "...";
        }

        return "Channel: " + getChannel() + " \nRecipient: " + getRecipient() + "\nMessage: " + preview + "\nCost: " + getCost();
    }
}