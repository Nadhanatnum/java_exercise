public class CentToInch {
    public static void main(String[] args) {
        double centimeter = 3.34;
        double inchesPerCentimeter = 0.393701;
        double inches = centimeter * inchesPerCentimeter;
        System.out.printf("จากการแปลง %.2f เซนติเมตร จะได้ %.6f นิ้ว\n", centimeter, inches);
    }
}
