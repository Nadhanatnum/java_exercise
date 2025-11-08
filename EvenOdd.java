import java.util.Scanner;
public class EvenOdd {
  public static void main(String args[]) {
    Scanner input = new Scanner(System.in);
    System.out.print("Please input integer: ");
    int n = input.nextInt();
    if (n% 2 == 1) System.out.println("เลขคี่");
    else System.out.println("เลขคู่");
  }
}