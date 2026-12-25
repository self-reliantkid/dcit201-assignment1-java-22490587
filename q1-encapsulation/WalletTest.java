// Senanu Yao Folikumah
// 22490587
// Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet sena = new MoMoWallet("Senanu Folikumah", "0230671955", "1234");
        MoMoWallet rose = new MoMoWallet("Rosemary Folikumah", "0242875663", "0987");

        System.out.println("Deposit 6000 to sena: " + sena.deposit(6000));
        System.out.println("Deposit -200 to rose: " + rose.deposit(-200));

        System.out.println("Withdraw from sena with wrong pin: " + sena.withdraw(200, "7790"));
        System.out.println("Withdraw from sena with right pin: " + sena.withdraw(250, "1234"));

        System.out.println("Transfer from sena to rose: " + sena.transfer(rose, 300, "1234"));
        System.out.println("Withdraw from rose: " + rose.withdraw(500, "0987"));
        System.out.println("Withdraw from sena above limit: " + sena.withdraw(5000, "1234"));

        System.out.println("Change pin for rose: " + rose.changePin("0987", "4567"));

        try {
            MoMoWallet invalid = new MoMoWallet("Number test", "0245", "0000");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught");
        }

        System.out.println(sena.toString());
        System.out.println(rose.toString());

    }
}