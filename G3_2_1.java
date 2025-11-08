 import java.util.Scanner;
 
 public class G3_2_1 {
     public static void main(String[]args){
     Scanner scanner = new Scanner(System.in);
     
     System.out.print("Enter first number(a):");
     int a = scanner.nextInt();
     System.out.print("Enter first number(b):");
     int b = scanner.nextInt();
     
     if(a>b){
         System.out.println("a>b");
     }else if (a<b){
         System.out.println("a<b");
     }else{
         System.out.println("a=b");
     }
     scanner.close();
     }
 }