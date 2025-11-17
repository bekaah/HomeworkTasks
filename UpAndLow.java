import java.util.Scanner;

public class UpAndLow {

    static Scanner sc = new Scanner(System.in);

    static void capitalLetters() {
        System.out.println("'a' will change to 'b' and 'A' to 'B'");
        System.out.println("Enter your text:");
        String text = sc.nextLine();
        int count = 0;
        char[] chars = text.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == 'a') {
                chars[i] = 'b';
                count++;
            } else if (chars[i] == 'A') {
                chars[i] = 'B';
                count++;
            }
        }

        String result = new String(chars);
        System.out.println(result);
        System.out.println(count);
    }

    public static void main(String[] args) {
        capitalLetters();
    }
}
