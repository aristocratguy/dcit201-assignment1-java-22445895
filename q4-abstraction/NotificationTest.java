// Name: Umar Mohammed Amin | Student ID: 22445895 | Question: 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        String longMessage = "This is a longer SMS message used to show that messages "
                + "over 160 characters are charged for more than one message segment. "
                + "The remaining words make this text exceed the first 160 characters.";

        service.add(new SmsNotification("0241234567", longMessage));
        service.add(new EmailNotification("student@example.com", "Your assignment is due soon."));
        service.add(new PushNotification("tok_12345678", "A new notice is available."));
        service.add(new SmsNotification("12345", "This recipient is invalid."));

        double totalCost = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", totalCost);
        service.scheduleAll("2026-11-20 09:00");
    }
}
