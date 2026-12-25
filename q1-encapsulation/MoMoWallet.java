// Senanu Yao Folikumah
// 22490587
// Question 1: Encapsulation

import java.math.BigDecimal;
import java.math.RoundingMode;

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;

        if (phoneNumber.length() != 10 || !phoneNumber.startsWith("0") || !phoneNumber.matches("[0-9]{10}") || pin.length() != 4 || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException();
        }
    }


    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        this.balance += amount;
        this.transactionCount += 1;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!pin.equals(this.pin) || amount <= 0 || amount > this.balance || amount + withdrawnToday > DAILY_LIMIT) {
            return false;
        }
        this.balance -= amount;
        this.withdrawnToday += amount;
        this.transactionCount += 1;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to.equals(this) || amount + withdrawnToday > DAILY_LIMIT || !this.withdraw(amount, pin) || !to.deposit(amount)) {
            return false;
        }
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!oldPin.equals(newPin) && newPin.length() == 4 && oldPin.equals(this.pin) && newPin.matches("[0-9]{4}")) {
            this.pin = newPin;
            return true;
        }
        return false;
    }


    public String getOwnerName() {
        return this.ownerName;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public double getBalance() {
        return this.balance;
    }

    public int getTransactionCount() {
        return this.transactionCount;
    }

    public String getMaskedPhone() {
        return this.phoneNumber.substring(0, 3) + "****" + this.phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return getOwnerName() + " (" + getMaskedPhone() + "): GHS " + BigDecimal.valueOf(getBalance()).setScale(2, RoundingMode.HALF_UP);
    }
}