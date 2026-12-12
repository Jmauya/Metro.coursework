A) 1. 
  
  interface PaymentMethod {
    void pay(double amount);
}

class CashPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Cash payment: " + amount);
    }
}

class CardPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Card payment: " + amount);
    }
}

interface NotificationSender {
    void send(String id);
}

class EmailNotification implements NotificationSender {
    public void send(String id) {
        System.out.println("Email: Completed " + id);
    }
}

class SmsNotification implements NotificationSender {
    public void send(String id) {
        System.out.println("SMS: Completed " + id);
    }
}

class FeeCalculator {
    public double calculateFee(double base) {
        return base;
    }
}

class AppointmentRepository {
    public void save(String id) {
        System.out.println("Saved: " + id);
    }
}

class ClinicService {
    private FeeCalculator feeCalculator;
    private PaymentMethod paymentMethod;
    private NotificationSender notificationSender;
    private AppointmentRepository repository;

    public ClinicService(FeeCalculator feeCalculator, PaymentMethod paymentMethod,
                         NotificationSender notificationSender, AppointmentRepository repository) {
        this.feeCalculator = feeCalculator;
        this.paymentMethod = paymentMethod;
        this.notificationSender = notificationSender;
        this.repository = repository;
    }

    public void process(String id, double base) {
        double fee = feeCalculator.calculateFee(base);
        System.out.println("Fee: " + fee);
        paymentMethod.pay(fee);
        notificationSender.send(id);
        repository.save(id);
    }
}

public class MainQ1 {
    public static void main(String[] args) {
        FeeCalculator calc = new FeeCalculator();
        AppointmentRepository repo = new AppointmentRepository();

        ClinicService tx1 = new ClinicService(calc, new CashPayment(), new EmailNotification(), repo);
        tx1.process("101", 500);

        System.out.println("---");

        ClinicService tx2 = new ClinicService(calc, new CardPayment(), new SmsNotification(), repo);
        tx2.process("102", 800);
    }
}

C)interface Registrable {
    void register();
}

interface VideoCallJoinable {
    void joinVideoCall();
}

class WalkInPatient implements Registrable {
    public void register() {
        System.out.println("Walk-in patient registered at clinic desk.");
    }
}

class RemotePatient implements Registrable, VideoCallJoinable {
    public void register() {
        System.out.println("Remote patient registered online.");
    }

    public void joinVideoCall() {
        System.out.println("Remote patient joined video consultation.");
    }
}

public class MainQ1c {
    public static void main(String[] args) {
        Registrable p1 = new WalkInPatient();
        p1.register();

        Registrable p2 = new RemotePatient();
        p2.register();
        ((VideoCallJoinable) p2).joinVideoCall();
    }
}



2.interface LaptopPackage {
    String getDescription();
    double getCost();
}

// a) Base packages
class BasicLaptop implements LaptopPackage {
    public String getDescription() {
        return "Basic laptop";
    }

    public double getCost() {
        return 45000;
    }
}

class ProLaptop implements LaptopPackage {
    public String getDescription() {
        return "Pro laptop";
    }

    public double getCost() {
        return 65000;
    }
}

// b) Decorator base and add-ons
abstract class PackageAddon implements LaptopPackage {
    protected LaptopPackage wrappedPackage;

    public PackageAddon(LaptopPackage wrappedPackage) {
        this.wrappedPackage = wrappedPackage;
    }
}

class MouseAddon extends PackageAddon {
    public MouseAddon(LaptopPackage wrappedPackage) {
        super(wrappedPackage);
    }

    public String getDescription() {
        return wrappedPackage.getDescription() + " + Mouse";
    }

    public double getCost() {
        return wrappedPackage.getCost() + 800;
    }
}

class ExtendedWarrantyAddon extends PackageAddon {
    public ExtendedWarrantyAddon(LaptopPackage wrappedPackage) {
        super(wrappedPackage);
    }

    public String getDescription() {
        return wrappedPackage.getDescription() + " + Extended warranty";
    }

    public double getCost() {
        return wrappedPackage.getCost() + 3000;
    }
}

// c (i) External Keyboard add-on
class KeyboardAddon extends PackageAddon {
    public KeyboardAddon(LaptopPackage wrappedPackage) {
        super(wrappedPackage);
    }

    public String getDescription() {
        return wrappedPackage.getDescription() + " + Keyboard";
    }

    public double getCost() {
        return wrappedPackage.getCost() + 1500;
    }
}

// c (ii) Discount Strategy
interface DiscountPolicy {
    double applyDiscount(double total);
}

class NoDiscount implements DiscountPolicy {
    public double applyDiscount(double total) {
        return total;
    }
}

class StudentDiscount implements DiscountPolicy {
    public double applyDiscount(double total) {
        return total * 0.90; // 10% off
    }
}

class FestivalDiscount implements DiscountPolicy {
    public double applyDiscount(double total) {
        return Math.max(0, total - 2000); // Tk. 2000 off
    }
}

class CheckoutOrder {
    private LaptopPackage pkg;
    private DiscountPolicy discountPolicy;

    public CheckoutOrder(LaptopPackage pkg, DiscountPolicy discountPolicy) {
        this.pkg = pkg;
        this.discountPolicy = discountPolicy;
    }

    public void setDiscountPolicy(DiscountPolicy discountPolicy) {
        this.discountPolicy = discountPolicy;
    }

    public void printSummary() {
        double rawTotal = pkg.getCost();
        double finalTotal = discountPolicy.applyDiscount(rawTotal);
        System.out.println(pkg.getDescription() + " | Tk. " + (int) rawTotal);
        System.out.println("Payable after discount: Tk. " + finalTotal);
    }
}

public class MainQ2 {
    public static void main(String[] args) {
        // Sample output
        LaptopPackage sample = new MouseAddon(new BasicLaptop());
        System.out.println(sample.getDescription() + " | Tk. " + (int) sample.getCost());

        System.out.println("---");

        // b) Basic + Mouse + Mouse
        LaptopPackage pkg1 = new MouseAddon(new MouseAddon(new BasicLaptop()));
        System.out.println(pkg1.getDescription() + " | Tk. " + (int) pkg1.getCost());

        // c (i) Basic + Mouse + Mouse + Keyboard
        LaptopPackage pkg2 = new KeyboardAddon(new MouseAddon(new MouseAddon(new BasicLaptop())));
        System.out.println(pkg2.getDescription() + " | Tk. " + (int) pkg2.getCost());

        // c (i) Pro + Warranty + Keyboard
        LaptopPackage pkg3 = new KeyboardAddon(new ExtendedWarrantyAddon(new ProLaptop()));
        System.out.println(pkg3.getDescription() + " | Tk. " + (int) pkg3.getCost());

        System.out.println("---");

        // c (ii) Basic + Mouse + Mouse + Keyboard with Student discount
        CheckoutOrder order = new CheckoutOrder(pkg2, new StudentDiscount());
        order.printSummary();
    }
}


3.abstract class Employee {
    private String id;
    private String name;

    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract double salary();

    // Overloaded display() methods
    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: Tk. " + salary());
    }

    public void display(String label) {
        System.out.println("[" + label + "] ID: " + id + ", Name: " + name + ", Salary: Tk. " + salary());
    }
}

class PermanentEmployee extends Employee {
    private double monthlySalary;

    public PermanentEmployee(String id, String name, double monthlySalary) {
        super(id, name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double salary() {
        return monthlySalary;
    }
}

class HourlyEmployee extends Employee {
    private int hours;
    private double rate;

    public HourlyEmployee(String id, String name, int hours, double rate) {
        super(id, name);
        this.hours = hours;
        this.rate = rate;
    }

    @Override
    public double salary() {
        return hours * rate;
    }
}

public class MainQ3 {
    public static void main(String[] args) {
        Employee[] employees = {
            new PermanentEmployee("E101", "Araf", 30000),
            new HourlyEmployee("E102", "Nadia", 120, 200)
        };

        for (Employee emp : employees) {
            emp.display();
            emp.display("Payroll Summary");
        }
    }
}


diffset

  interface PaymentMethod {
    void pay(double amount);
}

class CashPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Cash payment: " + amount);
    }
}

class CardPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Card payment: " + amount);
    }
}

interface NotificationSender {
    void send(String id);
}

class EmailNotification implements NotificationSender {
    public void send(String id) {
        System.out.println("Email: Completed " + id);
    }
}

class SmsNotification implements NotificationSender {
    public void send(String id) {
        System.out.println("SMS: Completed " + id);
    }
}

class FeeCalculator {
    public double calculateFee(double base) {
        return base;
    }
}

class ParcelRepository {
    public void save(String id) {
        System.out.println("Saved: " + id);
    }
}

class CourierService {
    private FeeCalculator feeCalculator;
    private PaymentMethod paymentMethod;
    private NotificationSender notificationSender;
    private ParcelRepository repository;

    public CourierService(FeeCalculator feeCalculator, PaymentMethod paymentMethod,
                          NotificationSender notificationSender, ParcelRepository repository) {
        this.feeCalculator = feeCalculator;
        this.paymentMethod = paymentMethod;
        this.notificationSender = notificationSender;
        this.repository = repository;
    }

    public void process(String id, double base) {
        double fee = feeCalculator.calculateFee(base);
        System.out.println("Fee: " + fee);
        paymentMethod.pay(fee);
        notificationSender.send(id);
        repository.save(id);
    }
}

public class MainQ1 {
    public static void main(String[] args) {
        FeeCalculator calc = new FeeCalculator();
        ParcelRepository repo = new ParcelRepository();

        CourierService tx1 = new CourierService(calc, new CashPayment(), new EmailNotification(), repo);
        tx1.process("101", 500);

        System.out.println("---");

        CourierService tx2 = new CourierService(calc, new CardPayment(), new SmsNotification(), repo);
        tx2.process("102", 800);
    }
}

1.(c)
  interface Registrable {
    void register();
}

interface CustomsClearable {
    void clearCustoms();
}

class DomesticParcel implements Registrable {
    public void register() {
        System.out.println("Domestic parcel registered.");
    }
}

class InternationalParcel implements Registrable, CustomsClearable {
    public void register() {
        System.out.println("International parcel registered.");
    }

    public void clearCustoms() {
        System.out.println("International parcel cleared customs.");
    }
}

public class MainQ1c {
    public static void main(String[] args) {
        Registrable p1 = new DomesticParcel();
        p1.register();

        Registrable p2 = new InternationalParcel();
        p2.register();
        ((CustomsClearable) p2).clearCustoms();
    }
}

2.
  interface FarePolicy {
    String getName();
    double calculateFare(double distanceKm);
}

class EconomyPolicy implements FarePolicy {
    public String getName() { return "Economy"; }
    public double calculateFare(double distanceKm) { return 40 + 12 * distanceKm; }
}

class ComfortPolicy implements FarePolicy {
    public String getName() { return "Comfort"; }
    public double calculateFare(double distanceKm) { return 70 + 18 * distanceKm; }
}

class PremiumPolicy implements FarePolicy {
    public String getName() { return "Premium"; }
    public double calculateFare(double distanceKm) { return 100 + 25 * distanceKm; }
}

// c (i) Night policy
class NightPolicy implements FarePolicy {
    public String getName() { return "Night"; }
    public double calculateFare(double distanceKm) { return 120 + 30 * distanceKm; }
}

// c (ii) Fare adjustment decorators
abstract class FareAdjustment implements FarePolicy {
    protected FarePolicy basePolicy;

    public FareAdjustment(FarePolicy basePolicy) {
        this.basePolicy = basePolicy;
    }
}

class SurgeAdjustment extends FareAdjustment {
    public SurgeAdjustment(FarePolicy basePolicy) {
        super(basePolicy);
    }

    public String getName() {
        return basePolicy.getName() + " + Surge";
    }

    public double calculateFare(double distanceKm) {
        return basePolicy.calculateFare(distanceKm) * 1.5;
    }
}

class TollAdjustment extends FareAdjustment {
    public TollAdjustment(FarePolicy basePolicy) {
        super(basePolicy);
    }

    public String getName() {
        return basePolicy.getName() + " + Toll";
    }

    public double calculateFare(double distanceKm) {
        return basePolicy.calculateFare(distanceKm) + 50;
    }
}

class Ride {
    private String rideId;
    private double distanceKm;
    private FarePolicy farePolicy;

    public Ride(String rideId, double distanceKm, FarePolicy farePolicy) {
        this.rideId = rideId;
        this.distanceKm = distanceKm;
        this.farePolicy = farePolicy;
    }

    public void setFarePolicy(FarePolicy farePolicy) {
        this.farePolicy = farePolicy;
    }

    public void printFare() {
        double fare = farePolicy.calculateFare(distanceKm);
        System.out.println("Ride " + rideId + " | " + farePolicy.getName() + " | Tk. " + fare);
    }
}

public class MainQ2 {
    public static void main(String[] args) {
        // Sample initial policy on 8-km ride (note: sample shows 136 for 8 km; formula 40 + 12*8 = 136)
        Ride ride = new Ride("101", 8, new EconomyPolicy());
        ride.printFare();

        System.out.println("--- c(i) Switching policies on 8-km ride ---");
        ride.setFarePolicy(new EconomyPolicy());
        ride.printFare();

        ride.setFarePolicy(new ComfortPolicy());
        ride.printFare();

        ride.setFarePolicy(new PremiumPolicy());
        ride.printFare();

        ride.setFarePolicy(new NightPolicy());
        ride.printFare();

        System.out.println("--- c(ii) Night + Surge + Toll on 8-km ride ---");
        FarePolicy nightSurgeToll = new TollAdjustment(new SurgeAdjustment(new NightPolicy()));
        ride.setFarePolicy(nightSurgeToll);
        ride.printFare();
    }
}

3.polymorphisom 
  abstract class Product {
    private String id;
    private String name;

    public Product(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract double finalPrice();

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Final Price: Tk. " + finalPrice());
    }

    public void display(String label) {
        System.out.println("[" + label + "] ID: " + id + ", Name: " + name + ", Final Price: Tk. " + finalPrice());
    }
}

class Electronics extends Product {
    private double price;

    public Electronics(String id, String name, double price) {
        super(id, name);
        this.price = price;
    }

    @Override
    public double finalPrice() {
        return price * 0.90; // 10% discount
    }
}

class Clothing extends Product {
    private double price;

    public Clothing(String id, String name, double price) {
        super(id, name);
        this.price = price;
    }

    @Override
    public double finalPrice() {
        return price * 0.80; 
    }
}

public class MainQ3 {
    public static void main(String[] args) {
        Product[] products = {
            new Electronics("P101", "Headphones", 2000),
            new Clothing("P102", "Jacket", 2000)
        };

      

        for (Product p : products) {
            p.display();
            p.display("Checkout");
        }
    }
}

