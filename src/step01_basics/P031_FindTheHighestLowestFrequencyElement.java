import java.util.Scanner;

/*
 * Problem 031: Find the highest/lowest frequency element
 *
 * Input:
 * Describe the expected input.
 *
 * Output:
 * Describe the expected output.
 */


public class P031_FindTheHighestLowestFrequencyElement {

  int arr[] = {2,4,7,2,4,7,8,9,5,3,2,4};
  int count=0;
  int frequencyCounter(int num){

      for(int i=0;i<arr.length;i++){
        if(arr[i]==num) count++;
      }
  return count;
  }


    public static void main(String[] args) {

        P031_FindTheHighestLowestFrequencyElement o = new P031_FindTheHighestLowestFrequencyElement();
      int FF =  o.frequencyCounter(2);
      System.out.println(FF);

 
    }
}
