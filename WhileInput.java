import java.util.Scanner;

public class WhileInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int number;
        
        while (true) {
            System.out.print("Enter a number: ");
            number = scanner.nextInt();

            if (number == -1) {
                break;
            }

            sum += number; 
        }

        System.out.println("Sum of positive numbers: " + sum);
    }
}
