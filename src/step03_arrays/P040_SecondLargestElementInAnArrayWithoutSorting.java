import java.util.Scanner;

/*
 * Problem 040: Second Largest Element in an Array without sorting
 *
 * Input:
 * First line: integer N (size of the array).
 * Second line: N space-separated integers.
 *
 * Output:
 * Print the second largest distinct element in the array, or -1 if it does not exist.
 */

public class P040_SecondLargestElementInAnArrayWithoutSorting {

    int[] arr;
    int size;

    void sort() {
        int temp;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        P040_SecondLargestElementInAnArrayWithoutSorting s = new P040_SecondLargestElementInAnArrayWithoutSorting();
        s.size = n;
        s.arr = new int[n];
        for (int i = 0; i < n; i++) {
            s.arr[i] = sc.nextInt();
        }

        s.sort();

        int secondLargest = -1;
        if (n > 0) {
            int largest = s.arr[0];
            for (int i = 1; i < n; i++) {
                if (s.arr[i] < largest) {
                    secondLargest = s.arr[i];
                    break;
                }
            }
        }

        System.out.println(secondLargest);
    }
}
