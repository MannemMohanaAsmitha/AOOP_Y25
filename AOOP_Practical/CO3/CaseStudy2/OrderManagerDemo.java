
class ProductManager {
    void createProduct() {
        System.out.println("Product created");
    }
}

class PaymentProcessor {
    void processPayment() {
        System.out.println("Payment processed");
    }
}

class DiscountCalculator {
    void calculateDiscount() {
        System.out.println("Discount calculated");
    }
}

class InvoiceGenerator {
    void generateInvoice() {
        System.out.println("Invoice generated");
    }
}

class DeliveryScheduler {
    void scheduleDelivery() {
        System.out.println("Delivery scheduled");
    }
}

public class OrderManagerDemo {
    public static void main(String[] args) {

        System.out.println("IMPROVED E-COMMERCE SYSTEM");

        ProductManager product = new ProductManager();
        PaymentProcessor payment = new PaymentProcessor();
        DiscountCalculator discount = new DiscountCalculator();
        InvoiceGenerator invoice = new InvoiceGenerator();
        DeliveryScheduler delivery = new DeliveryScheduler();

        product.createProduct();
        payment.processPayment();
        discount.calculateDiscount();
        invoice.generateInvoice();
        delivery.scheduleDelivery();
    }
}
