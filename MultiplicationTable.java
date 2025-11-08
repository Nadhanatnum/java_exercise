import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("n = ");
        int n = input.nextInt();
        input.close();
        
        for (int i = 1; i <= 12 ; i++){
        System.out.println(n + " * " + i + " = " + (n * i ));
        }
    }
}
