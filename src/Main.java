public class Main {

    static class Order {
        String productName;
        int quantity;
        double price;

        Order(String productName, int quantity, double price) {
            this.productName = productName;
            this.quantity = quantity;
            this.price = price;
        }
    }

    static class PriceCalculator {
        double calculate(Order order) {
            return order.quantity * order.price * 0.9;
        }
    }

    static class PaymentProcessor {
        void process(String paymentDetails) {
            System.out.println("Payment processed using: " + paymentDetails);
        }
    }

    static class EmailService {
        void send(String email) {
            System.out.println("Confirmation email sent to: " + email);
        }
    }

    interface SalaryCalculator {
        double calculateSalary();
    }

    static class PermanentEmployee implements SalaryCalculator {
        double baseSalary;

        PermanentEmployee(double baseSalary) {
            this.baseSalary = baseSalary;
        }

        public double calculateSalary() {
            return baseSalary * 1.2;
        }
    }

    static class ContractEmployee implements SalaryCalculator {
        double baseSalary;

        ContractEmployee(double baseSalary) {
            this.baseSalary = baseSalary;
        }

        public double calculateSalary() {
            return baseSalary * 1.1;
        }
    }

    static class InternEmployee implements SalaryCalculator {
        double baseSalary;

        InternEmployee(double baseSalary) {
            this.baseSalary = baseSalary;
        }

        public double calculateSalary() {
            return baseSalary * 0.8;
        }
    }

    interface Printer {
        void print(String content);
    }

    interface Scanner {
        void scan(String content);
    }

    interface Fax {
        void fax(String content);
    }

    static class AllInOnePrinter implements Printer, Scanner, Fax {
        public void print(String content) {
            System.out.println("Printing: " + content);
        }

        public void scan(String content) {
            System.out.println("Scanning: " + content);
        }

        public void fax(String content) {
            System.out.println("Faxing: " + content);
        }
    }

    static class BasicPrinter implements Printer {
        public void print(String content) {
            System.out.println("Printing: " + content);
        }
    }

    interface MessageSender {
        void send(String message);
    }

    static class EmailSender implements MessageSender {
        public void send(String message) {
            System.out.println("Email sent: " + message);
        }
    }

    static class SmsSender implements MessageSender {
        public void send(String message) {
            System.out.println("SMS sent: " + message);
        }
    }

    static class NotificationService {
        private MessageSender sender;

        NotificationService(MessageSender sender) {
            this.sender = sender;
        }

        void notifyUser(String message) {
            sender.send(message);
        }
    }

    public static void main(String[] args) {

        Order order = new Order("Phone", 1, 300000);
        PriceCalculator calculator = new PriceCalculator();
        System.out.println("Total price: " + calculator.calculate(order));

        PaymentProcessor payment = new PaymentProcessor();
        payment.process("Credit Card");

        EmailService email = new EmailService();
        email.send("test@mail.com");

        SalaryCalculator employee = new PermanentEmployee(200000);
        System.out.println("Salary: " + employee.calculateSalary());

        Printer printer = new BasicPrinter();
        printer.print("Hello");

        MessageSender sender = new SmsSender();
        NotificationService service = new NotificationService(sender);
        service.notifyUser("Welcome!");
    }
}
