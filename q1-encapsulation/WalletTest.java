// Name: Umar Mohammed Amin | Student ID: 22445895 | Question: 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0209876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(6000.00));
        System.out.println("Invalid deposit: " + ama.deposit(0.00));
        System.out.println("Withdrawal with wrong PIN: " + ama.withdraw(100.00, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(1000.00, "1234"));
        System.out.println("Transfer to Kojo: " + ama.transfer(kojo, 500.00, "1234"));
        System.out.println("Withdrawal larger than balance: " + ama.withdraw(10000.00, "1234"));
        System.out.println("Withdrawal over daily limit: " + ama.withdraw(4000.00, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));

        try {
            new MoMoWallet("Invalid Number", "241234567", "1111");
            System.out.println("Invalid phone number: not caught");
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid phone number caught: " + exception.getMessage());
        }

        System.out.println("\nWallets at the end:");
        System.out.println(ama);
        System.out.println(kojo);
        System.out.println("Ama transaction count: " + ama.getTransactionCount());
        System.out.println("Kojo transaction count: " + kojo.getTransactionCount());
    }
}
