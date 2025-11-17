package org.example;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = scanner.nextLine();
        scanner.close();
        int count = str.length() - str.replace("a", "b").replace("b", "a").replace("A", "B").replace("B", "A").length();
        String result = str.replace("a", "b").replace("b", "a").replace("A", "B").replace("B", "A").replace("b", "a").replace("A", "B").replace("B", "A");
        System.out.println(result);
        System.out.println(count);
    }
}
