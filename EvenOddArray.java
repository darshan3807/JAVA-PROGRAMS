import java.util.Scanner;

public class EvenOddArray {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        int evenNumber = 0;
        int oddNumber = 0;

        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];

        System.out.println("Enter " + size + " integers in one line:");
        
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        System.out.println("\n--- Results ---");

        System.out.print("Even Numbers: ");
            for (int i = 0; i < numbers.length; i++) {
                if (numbers[i] % 2 == 0) {
                    System.out.print(numbers[i] + " is on postion of "+ i );
                    System.out.println();
                    evenNumber++;
                }
            }

            System.out.println();

            System.out.print("Odd Numbers: ");
            for (int i = 0; i < numbers.length; i++) {
                if (numbers[i] % 2 != 0) {
                     System.out.print(numbers[i] + " is on postion of "+ i );
                     System.out.println();
                    oddNumber++;
                }
            }
        

        System.out.println("EVEN COUNT = " +evenNumber ); 
        System.out.println("ODD COUNT = " +oddNumber  );

        scanner.close();
    }
}