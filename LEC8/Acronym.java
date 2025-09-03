package LEC8;

import java.util.Scanner;

public class Acronym {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a phrase: ");
        String phrase = sc.nextLine();

        String acronym = createAcronym(phrase);
        System.out.println("Acronym: " + acronym);
    }

    public static String createAcronym(String phrase) {
        String[] words = phrase.split("\\s+"); // split by spaces
        StringBuilder sb = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                sb.append(Character.toUpperCase(word.charAt(0)));
            }
        }

        return sb.toString();
    }
}
