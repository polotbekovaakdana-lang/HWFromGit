package org.example;

public class Task1 {
    static void main() {
        String msg = "aabbccabadef";
        System.out.println(msg.replace('a', 'b'));
        int count = msg.length() - msg.replace("a", "").length();
        System.out.println(count);
    }
}
