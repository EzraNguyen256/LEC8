package LEC8;

import java.util.Scanner;

public class Count{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        int wordCount = countWords(input);
        System.out.println("The number of words in the string is: " + wordCount);
    }

    public static int countWords(String str) {
        str = str.trim(); 
        if (str.isEmpty()) {
            return 0;
        }

        String[] words = str.split("\\s+"); 
        return words.length;
    }
}
