 import java.util.Scanner;
 
 public class Even {
     public static void main(String[]args){
     Scanner input = new Scanner(System.in);
     System.out.print("ป้อนตัวเลข: ");
     int n = input.nextInt();
     int i = 1;
     do{
         if(i%2==0) System.out.print(i+" ");
         i++;
     }while (i<=n);
    }
     }