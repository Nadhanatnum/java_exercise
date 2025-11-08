public class Split {
    public static void main(String[] args) {
        String phoneWithDash1 = "123-456-7890";
        String phoneWithDash2 = "02-855-0000";
        String phoneWithoutDash1 = phoneWithDash1.replaceAll("-",  "");
        String phoneWithoutDash2 = phoneWithDash2.replaceAll("-",  "");

        System.out.println("Phone 1 without dashes: " + phoneWithoutDash1);
        System.out.println("Phone 2 without dashes: " + phoneWithoutDash2);
    }
}
