import java.util.Scanner;

/*
 * Problem 006: For loops
 *
 * Input:
 * A single line containing two space-separated integers N and K.
 *
 * Output:
 * Using a for loop, print the first K multiples of N (N*1, N*2, ..., N*K) on one line, separated by spaces.
 * 
 * Example:
 * Input:
 * 3 4
 * Output:
 * 3 6 9 12
 */

public class P006_ForLoops {
 static int K,N;
    void result() {
   for(int i=1;i<=K;i++){
    System.out.print(" "+N*i);
   }
    }

    public static void main(String[] args) {
        P006_ForLoops o = new P006_ForLoops();
        Scanner sc = new Scanner(System.in);
       System.out.println("Enter your number");
       N = sc.nextInt();
       System.out.println("How many multiples you want");
       K = sc.nextInt();
        o.result();
    }
}
