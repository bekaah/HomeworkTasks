package org.example;

import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String word = input.nextLine().trim();
        if (word.equalsIgnoreCase("mantu")) {
            System.out.println("NO");
        } else {
            System.out.println("YES");
        }
    }
}
