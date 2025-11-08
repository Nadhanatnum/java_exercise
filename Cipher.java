import java.util.Scanner;

public class Cipher {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
       
        String text = sc.nextLine();
        int shift = sc.nextInt();
        
  
        text = text.toLowerCase();
        
      
        StringBuilder result = new StringBuilder();

      
        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
               
                int shifted = (c - 'a' + shift) % 26;
                if (shifted < 0) shifted += 26; 
                result.append((char) ('a' + shifted));
            } else {
                result.append(c);
            }
        }


        System.out.println(result.toString());
    }
}
