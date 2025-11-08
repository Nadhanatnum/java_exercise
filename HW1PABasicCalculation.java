import java.util.Scanner;

public class HW1PABasicCalculation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("ป้อนค่า n:  ");
        double n = scanner.nextDouble();

        System.out.print("ป้อนค่า m:  ");
        double m = scanner.nextDouble();

        System.out.print("เลือกเครื่องหมายการคำนวณ (+,  -,  *,  /,  ^):  ");
        char operator = scanner.next().charAt(0);

        double result;

        switch (operator) {
            case '+': 
                result = n + m;
                break;
            case '-': 
                result = n - m;
                break;
            case '*': 
                result = n * m;
                break;
            case '/': 
                if (m != 0) {
                    result = n / m;
                } else {
                    System.out.println("Error:  หารด้วยศูนย์ไม่ได้");
                    return;
                }
                break;
            case '^': 
                result = Math.pow(n,  m);
                break;
            default: 
                System.out.println("Error:  ตัวดำเนินการไม่ถูกต้อง");
                return;
        }

        System.out.println("ผลลัพธ์:  " + result);
    }
}
