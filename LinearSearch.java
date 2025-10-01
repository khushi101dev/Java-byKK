public class LinearSearch {
    public static void main(String[] args) {
      int[] num = { 23, 45, 1,2 , 19, -3, -16, 11};
      int target = 8;
     // int  ans = search( num, target);
      System.out.println(search(num,target)); 
    }
static  int search(int [] num, int target){
        if(num.length==0){
            return -1 ;
        }
        for (int i = 0; i < num.length; i++) {
            // check for element at every index if it is = target 
            int element = num[i];
            if(element== target){ 
                return i ;
            }
            
            
        }
        // this line will execute if none of the return statements above have executed hence the target not found
return -1 ; 
    }
    
    }
