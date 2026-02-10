package org.example;

public class CardPayment implements PaymentMethod, PaymentProcessor {
    @Override
    public void pay (int  amount) {
        System.out.println("CardPayment is paying " + amount + "dollars.\n");
    }
    @Override
    public void name() {
        System.out.println("This is CardPayment payment method.\n");
    }
    @Override
    public void process(PaymentMethod method, int amount){
        System.out.println("CardPayment is processing " + amount + " dollars\n");
    }
    public String getName(){return "CardPayment Method";}
}
