import java.util.Scanner;

public class Switch {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in) ;
String fruit = sc.next();
switch(fruit) {
    case "Apple":
        System.out.println("A sweet red fruit");
        break;
case "Mango" :
    System.out.println("King of fruit");
break;
case "orange":
System.out.println("round fruit");
break;
    default:
    System.out.println("please enter valid fruit");

}
}
    
}