package DIP.after;

// Both EmailSender and SMSSender will follow this interface
interface MessageSender {
    void sendMessage(String msg);
}

class EmailSender implements MessageSender {

    public void sendMessage(String msg) {
        System.out.println("Email: " + msg);
    }
}

class SMSSender implements MessageSender {

    public void sendMessage(String msg) {
        System.out.println("SMS: " + msg);
    }
}

class NotificationService {

    // Depend on the interface, not a specific messaging service.
    private final MessageSender sender;

    // The sender is provided from outside instead of creating it here.
    public NotificationService(MessageSender sender) {
        this.sender = sender;
    }

    public void notifyUser(String msg) {
        sender.sendMessage(msg);
    }
}

public class Main {

    public static void main(String[] args) {

        // Want to send an email? Pass an EmailSender object.
        NotificationService viaEmail =
                new NotificationService(new EmailSender());

        viaEmail.notifyUser("Your order has been shipped!");

        // Want to send an SMS instead? Just pass an SMSSender object.
        // No changes needed inside NotificationService.
        NotificationService viaSMS =
                new NotificationService(new SMSSender());

        viaSMS.notifyUser("Your order has been shipped!");
    }
}
