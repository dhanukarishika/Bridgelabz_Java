/*
 * Q10. Override payment methods polymorphically
 * Practice the problem with a small runnable example.
 */
package EncPolyAbs;

public class PaymentProcessing {
    // Demonstrate this operation using the relevant Java API.
    interface Payment {
        void pay(double amount);
    }
    static class CardPayment implements Payment {
        public void pay(double amount) {
            System.out.println("Card: " + amount);
        }
    }
    static class CashPayment implements Payment {
        public void pay(double amount) {
            System.out.println("Cash: " + amount);
        }
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        for(Payment payment : new Payment[] {
            new CardPayment(), new CashPayment()
        }) payment.pay(100);
    }
}
