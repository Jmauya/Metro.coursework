package SRP.before;

class InvoiceProcessor {
    // Responsibility 1: calculating the invoice total
    public double calculateTotal(double[] items) {
        double total = 0;
        for (double item : items) {
            total += item;
        }
        return total;
    }

    // Responsibility 2: saving the invoice
    public void saveToFile(String invoiceText) {
        System.out.println("Writing to invoice.txt: " + invoiceText);
    }

    // Responsibility 3: sending the invoice to the customer
    public void emailToCustomer(String email, String invoiceText) {
        System.out.println("Emailing " + email + ": " + invoiceText);
    }
}

public class Main {

    public static void main(String[] args) {

        InvoiceProcessor processor = new InvoiceProcessor();

        double[] items = {100, 200, 300};

        double total = processor.calculateTotal(items);

        String invoice = "Invoice Total: " + total;

        processor.saveToFile(invoice);
        processor.emailToCustomer("customer@gmail.com", invoice);
    }
}