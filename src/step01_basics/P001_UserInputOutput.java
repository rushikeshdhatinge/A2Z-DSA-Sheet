import java.util.Scanner;

/*
 * Problem 001: User Input / Output
 *
 * Input:
 * Enter a value (e.g., an integer or string) via standard input.
 *
 * Output:
 * Print the entered value.
 */
  
public class P001_UserInputOutput {

    public static void main(String[] args) {
       
      Scanner sc = new Scanner(System.in);
        // Write your solution here
        System.out.println("Enter the Number");
        int num = sc.nextInt();
        System.out.println("Enter your Name");
        String name = sc.next();
        System.out.println(num);
        System.out.println(name);          

    }
}
