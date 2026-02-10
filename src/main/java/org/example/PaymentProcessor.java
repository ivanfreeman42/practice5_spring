package org.example;

public interface PaymentProcessor {
    void process(PaymentMethod method, int amount);
    default void payWithFee(int amount, int fee){
        System.out.println("Payment with amount " + amount + " and fee " + fee);
    }
}
