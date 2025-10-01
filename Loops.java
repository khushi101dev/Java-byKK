import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*
         * Syntax of loops
         * for(intilisation; conditon;increment/decrement){
         * // body}
         * Q print number from 1 to 5
         */
       // for(int i=1;i<=5;i++){
      //      System.out.println(i);
      int n =sc.nextInt();
      for (int i = 1; i <= n; i++) {
        System.out.println("Hello World!");
      }
        }
    }
