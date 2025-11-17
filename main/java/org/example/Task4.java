package org.example;

import java.util.Scanner; // импортируем Scanner

public class Task4 { // объявление класса
    public static void main(String[] args) { // точка входа программы

        Scanner scanner = new Scanner(System.in); // создаём объект Scanner для чтения ввода
        String msg = scanner.nextLine(); // считываем всю строку, введённую пользователем
        scanner.close(); // закрываем Scanner

        int spaceIndex = msg.indexOf(' '); // ищем индекс первого пробела

        // если пробела нет, берём всю строку; если есть — берем подстроку до пробела
        String firstWord = spaceIndex == -1 ? msg : msg.substring(0, spaceIndex);

        System.out.println(firstWord); // выводим первое слово
    }
}

