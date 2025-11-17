package org.example;

import java.util.Scanner;

public class Task5 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        int end;
        for(end = input.length(); end > 0 && input.substring(end - 1, end).equals(" "); --end) {
        }

        int lastSpace = input.lastIndexOf(" ", end - 1);
        String lastWord = input.substring(lastSpace + 1, end);
        System.out.println(lastWord);
    }
}
