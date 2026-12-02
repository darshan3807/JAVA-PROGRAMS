
//     public static void main(String [] args){

//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter the two numbers:");

//         int p = sc.nextInt();
//         int q = sc.nextInt();

//         if(p>q){
//             System.out.println("Integer "+ p + " Is the Largest Number");
//         }

//         else if(q>p){
//             System.out.println("Integer " +q + " is the Largest Number");
//         }
        
//         else{
//             System.out.println("Both are Same number");
//         }

//         sc.close();
//     }
// }
import java.util.Scanner;
public class EvenOdd{

    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");

        int n = sc.nextInt();

        if(n%2==0){
            System.out.println("The Number " + n + " is Even");
        }

        else{
            System.out.println("The Number " + n + " is Odd");
        }

        sc.close();
    }
}