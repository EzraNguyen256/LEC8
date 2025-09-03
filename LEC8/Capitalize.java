import java.util.Scanner;

public class Capitalize {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter full name: ");
        String s = sc.nextLine();

       
        s = s.trim();

        
        String[] words = s.split("\\s+");

        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            
            String normalized = word.substring(0, 1).toUpperCase() +
                                word.substring(1).toLowerCase();
            sb.append(normalized);

            if (i < words.length - 1) {
                sb.append(" ");
            }
        }

       
        System.out.println("Normalized name: " + sb.toString());
    }
}
