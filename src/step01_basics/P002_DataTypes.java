import java.util.Scanner;

/*
 * Problem 002: Data Types
 *
 * Input:
 * Single line: a Java primitive type name (byte, short, int, long, float, double, char, or boolean).
 *
 * Output:
 * Print its size in bytes (1 for boolean), or Invalid if unrecognized.
 */

public class P002_DataTypes {


  int age;
  String name;
  boolean isStudent;
  char Grade;

  P002_DataTypes(int a,String n , boolean i, char g){
    
          this.age = a;
          this.name = n;
          this.isStudent= i ;
          this.Grade= g;
  }
  void show(){

  System.out.println("Int "+age);
  System.out.println("String "+name);
  System.out.println("boolean "+isStudent);
  System.out.println("Char "+Grade);

  }

    public static void main(String[] args) {

        // Write your solution here
        //
        P002_DataTypes o = new P002_DataTypes(24,"Rushi",true,'A');
        o.show();

         

    }
}
