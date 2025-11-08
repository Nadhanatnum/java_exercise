import java.util.Scanner;

public class Sum2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("n = ");
        int n = input.nextInt();
        System.out.print("m = ");
        int m = input.nextInt();
        
        int sum = 0;
        for (int i = n; i <= m; i++) {
            sum += i; 
            
        }
        System.out.println("sum = " + sum);
        input.close();
    }
}
