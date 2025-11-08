import java.util.Scanner;

public class StringFormat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input your name: ");
        String text = input.nextLine();
        text = text.trim().toLowerCase();
        System.out.println("Lowercase: " + text);


        String[] words = text.split("\\s+");
        StringBuilder result = new StringBuilder();

     
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                      .append(word.substring(1))
                      .append(" ");
            }
        }

        System.out.println("Capitalized: " + result.toString().trim());
        input.close();
    }
}
