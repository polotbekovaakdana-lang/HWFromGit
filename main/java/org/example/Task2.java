package org.example;

import java.util.Scanner;

public class Task2 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String msg = scanner.nextLine();
        scanner.close();
        int count = msg.length() - msg.replace("a", "").replace("A", "").length();
        String result = msg.replace('a', 'b').replace('A', 'B');
        System.out.println(result);
        System.out.println(count);
    }
}
