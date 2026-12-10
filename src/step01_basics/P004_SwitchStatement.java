import java.util.Scanner;

/*
 * Problem 004: Switch Statement
 *
 * Input:
 * Single line: integer D (1 to 7).
 *
 * Output:
 * Using switch, print the day name (Monday for 1 through Sunday for 7), or Invalid otherwise.
 */

public class P004_SwitchStatement {

    void result(int num) {
        switch(num){
          case 1 : System.out.println("Monday"); break ;
          case 2 : System.out.println("Thusday"); break ;
          case 3 : System.out.println("Wednesday"); break ;
          case 4 : System.out.println("Thurday"); break ;
          case 5 : System.out.println("Friday"); break ;
          case 6 : System.out.println("Saterday"); break ;
          case 7 : System.out.println("Sunday"); break ;
          default : System.out.println("Enter Proper Number");
        }
    }

    public static void main(String[] args) {
        P004_SwitchStatement o = new P004_SwitchStatement();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number");
        int num = sc.nextInt();
        o.result( num);
    }
}
