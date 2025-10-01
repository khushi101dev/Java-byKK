import java.util.*;

public class Array{
    public static void main(String[] args) {
        int arr[][]=new int [3][3];
        System.out.println(arr.length);
Scanner sc = new Scanner(System.in);
        for(int row =0; row < arr.length; row++){
            for(int col =0; col <arr[row].length; col++){
                arr[row][col]= sc.nextInt();
            }
        }
        // Output
      /*   for(int row=0; row< arr.length; row++){
          for(int col=0; col<arr[row].length;col++){
                System.out.print(arr[row][col]);
            }
            System.out.println(); 
            System.out.println(Arrays.toString(arr[row])); */
            // Enchanced for Loop
        for(int[] a: arr){
            System.out.println(Arrays.toString(a));
        }
        }
    }
