package DIP.before;

class EmailSender {

    public void sendMessage(String msg) {
        System.out.println("Email: " + msg);
    }
}

class NotificationService {

    // NotificationService is directly creating an EmailSender object.
    // This makes it difficult to switch to SMS or another service.
    private EmailSender sender = new EmailSender();

    public void notifyUser(String msg) {
        sender.sendMessage(msg);
    }
}

public class Main {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.notifyUser("Your order has been shipped!");
    }
}
