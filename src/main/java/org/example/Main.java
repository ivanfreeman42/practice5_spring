package org.example;

import javax.smartcardio.Card;

public class Main {
    static void main(String[] args) {
        CardPayment c = new CardPayment();
        PayPalPayment p = new PayPalPayment();
        //test CardPayment
        c.name();
        c.pay(50);
        c.payWithFee(25,15);
        c.process(c,50);
        //test PayPalPayment
        p.name();
        p.pay(50);
        p.payWithFee(25,15);
        p.process(p,50);


        System.out.println("\n\n");
        //test DailyReport
        DailyReport d = new DailyReport();
        d.generate();
        //test MultiNotifier
        MultiNotifier m = new MultiNotifier();
        m.send();
    }
}
