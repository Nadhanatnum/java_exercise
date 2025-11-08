public class ComplexEquation {
    public static void main(String[] args) {

        double a1 = 3;
        double b1 = 4;
        double c1 = 16;
        double d1 = 2;
        double e1 = 3;
        double f1 = 7.5;
        
        double z1 = calculateResult(a1, b1, c1, d1, e1, f1);
        System.out.printf("The result of the equation is: %.2f%n", z1);
        
        double a2 = 1;
        double b2 = 2;
        double c2 = 4;
        double d2 = 2;
        double e2 = 2;
        double f2 = 2;
        
        double z2 = calculateResult(a2, b2, c2, d2, e2, f2);
        System.out.printf("The result of the equation is: %.2f%n", z2);
    }
    
    private static double calculateResult(double a, double b, double c, double d, double e, double f) {
        return (Math.pow(a, 2) + Math.pow(b, 2)) * Math.sqrt(c) / (d + e) + Math.log(f);
    }
}
