package org.example;

public class DailyReport extends ReportGenerator{
    @Override
    public void process() {
        System.out.println("DAILY REPORT is processing...");
    }
    @Override
    public void send() {
        System.out.println("DAILY REPORT is sending...");
    }
}
