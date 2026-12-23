
interface Payment {
    void pay(double amount);
}

interface Refundable {
    void refund(double amount);
}

class CreditCardPayment implements Payment, Refundable {

    public void pay(double amount) {
        System.out.println("Credit Card payment: " + amount);
    }

    public void refund(double amount) {
        System.out.println("Credit Card refund: " + amount);
    }
}

class CashOnDelivery implements Payment {

    public void pay(double amount) {
        System.out.println("Cash on Delivery: " + amount);
    }
}

interface Discount {
    double applyDiscount(double amount);
}

class FestivalDiscount implements Discount {

    public double applyDiscount(double amount) {
        return amount - (amount * 0.20);
    }
}

class NoDiscount implements Discount {

    public double applyDiscount(double amount) {
        return amount;
    }
}

public class PaymentDiscountDemo {

    public static void main(String[] args) {

        System.out.println("PAYMENT AND DISCOUNT SYSTEM");

        Payment p1 = new CreditCardPayment();
        Payment p2 = new CashOnDelivery();

        p1.pay(1000);
        p2.pay(1000);

        Refundable refund = new CreditCardPayment();
        refund.refund(500);

        Discount d1 = new FestivalDiscount();
        Discount d2 = new NoDiscount();

        System.out.println("Festival price: " +
                d1.applyDiscount(1000));

        System.out.println("Normal price: " +
                d2.applyDiscount(1000));
    }
}
