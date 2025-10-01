import java.util.Scanner;

public class TypeCasting {
    public static void main(String[] args) {
        Scanner sc=new Scanner( System.in);
      //  float num =sc.nextFloat();
      //
      //  System.out.println(num);
      byte b=42;
      char c= 'a';
      short s =1024;
      int i = 50000; 
      float f =5.67f;
      double d = 0.1234;
      double result =(f*b)+(i/c)-(d-s);
      System.out.println(result);
    }
}
