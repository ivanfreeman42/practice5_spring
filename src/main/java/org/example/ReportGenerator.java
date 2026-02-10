package org.example;

public abstract class ReportGenerator {
     public final void generate(){
         process();
         send();
     }
     abstract public void process();
     abstract public void send();
}
