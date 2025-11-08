import java.util.Scanner;
public class MyClass {
    public static void main(String args[]) {
        java.util.Scanner input = new java.util.Scanner(System.in);
        int matrix[][] = new int[5][4];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                matrix[i][j] = input.nextInt();
            }
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println("");
        }
        input.close();
    } 
} 