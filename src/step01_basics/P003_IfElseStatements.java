import java.util.Scanner;

/*
 * Problem 003: If Else statements
 *
 * Input:
 * Single line: integer marks (0 to 100).
 *
 * Output:
 * Print the grade using if-else: A (>=90), B (>=75), C (>=60), D (>=40), or F (<40).
 */

public class P003_IfElseStatements {

void result(int num){


  
        if(num>=90){
                System.out.println("A");

        } else if (num>=75){
              System.out.println("B");

        } else if (num>=60){
                    System.out.println("C");

        }  else if (num>=40){
                      System.out.println("D");

        }else{
                      System.out.println("F");

        }        
      }




    public static void main(String[] args) {
            
      P003_IfElseStatements o = new P003_IfElseStatements();
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter your number");
      int num = sc.nextInt();
      System.out.println("Your grade is ");
      o.result(num);
        
      
    }
}
