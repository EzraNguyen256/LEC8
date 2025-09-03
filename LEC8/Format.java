package LEC8;

import java.util.Scanner;

public class Format {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number string: ");
        String number = sc.nextLine();

        String formatted = addCommas(number);
        System.out.println("Formatted number: " + formatted);
    }

    public static String addCommas(String digits) {
        StringBuilder sb = new StringBuilder(digits);

        int length = sb.length();
        int count = 0;

        for (int i = length - 1; i > 0; i--) {
            count++;
            if (count % 3 == 0) {
                sb.insert(i, ",");
            }
        }

        return sb.toString();
    }
}
