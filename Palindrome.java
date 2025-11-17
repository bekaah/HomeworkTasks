package org.example;
import java.util.Scanner;
public class Palindrome {
    public static void checkPalindrome() {
        Scanner input = new Scanner(System.in);
        String word = input.nextLine();

        boolean isPalindrome = true;
        int len = word.length();

        for (int i = 0; i < len / 2; i++) {
            if (word.charAt(i) != word.charAt(len - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }
        if (isPalindrome) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    public static void main(String[] args) {
        checkPalindrome();
    }
}
