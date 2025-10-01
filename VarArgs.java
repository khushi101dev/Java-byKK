import java.util.*;

public class VarArgs {
    public static void main(String[] args) {
      fun(2,3,4,5,6,56,65,78,98,37)  ;
     // multiple(2,3,"khushi", "muskan");
    }
   // static void multiple(int a , int b , String...v);
    static void fun(int...v){
        System.out.println(Arrays.toString(v));
    }
}
