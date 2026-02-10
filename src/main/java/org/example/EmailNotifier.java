package org.example;

public interface EmailNotifier {
    default void send(){
        System.out.println("Sending via E-mail\n");
    }
}
