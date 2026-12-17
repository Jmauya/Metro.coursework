package SRP.after;
// This class only handles invoice calculations
class InvoiceCalculator {

    public double calculateTotal(double[] items) {
        double total = 0;

        for (double item : items) {
            total += item;
        }

        return total;
    }
}

// This class only handles saving invoices
class InvoiceFileSaver {

    public void saveToFile(String invoiceText) {
        System.out.println("Writing to invoice.txt: " + invoiceText);
    }
}

// This class only handles emailing invoices
class InvoiceMailer {

    public void emailToCustomer(String email, String invoiceText) {
        System.out.println("Emailing " + email + ": " + invoiceText);
    }
}

public class Main {

    public static void main(String[] args) {

        InvoiceCalculator calculator = new InvoiceCalculator();
        InvoiceFileSaver saver = new InvoiceFileSaver();
        InvoiceMailer mailer = new InvoiceMailer();

        double[] items = {100, 200, 300};

        double total = calculator.calculateTotal(items);

        String invoice = "Invoice Total: " + total;

        saver.saveToFile(invoice);
        mailer.emailToCustomer("customer@gmail.com", invoice);
    }
}