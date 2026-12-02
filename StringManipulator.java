import java.util.Scanner;

public class StringManipulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a string CH: ");
        String ch = scanner.nextLine();

        System.out.println("Enter the String CH1: ");
        String ch1 = scanner.nextLine();

        System.out.println("Enter the String CH2: ");
        String ch2 = scanner.nextLine();

        String reverse = " ";
        
        String upperCase = ch.toUpperCase();
        System.out.println("Uppercase: " + upperCase);
        
        String lowerCase = ch1.toLowerCase();
        System.out.println("Lowercase: " + lowerCase);
        
        String CharAt = ch2.charAt(3) + "";
        System.out.println("Character at index 3: " + CharAt);
        
        int length = ch.length();
        System.out.println("Length: " + length);

        String Concat = ch1 + " " + ch2;
        System.out.println("Concatenation: " + Concat);
        
        for(int i = ch2.length() - 1; i >= 0; i--) {
            reverse = reverse + ch2.charAt(i);
        }   

        System.out.println("Original: " + ch2);
        System.out.println("Reversed: " + reverse);

        scanner.close();
    }
}