package org.example;

public class PayPalPayment implements PaymentMethod, PaymentProcessor{
    @Override
    public void pay (int  amount) {
        System.out.println("PayPal is paying " + amount + "dollars.\n");
    }
    @Override
    public void name() {
        System.out.println("This is PayPal payment method.\n");
    }
    @Override
    public void process(PaymentMethod method, int amount){
        System.out.println("PayPal is processing " + amount + " dollars\n");
    }
    public String getName(){return "PayPal Payment Method";}
}
