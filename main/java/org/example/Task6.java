package org.example;

import java.util.Scanner;

public class Task6 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = scanner.nextLine();
        int indexOfSubStr = str.indexOf(str);
        System.out.println(indexOfSubStr);
    }
}
