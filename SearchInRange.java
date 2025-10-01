public class SearchInRange {
    public static void main(String[] args) {
        int[]num ={ 18,12,-7,3,14,28};
        int target = -7;
        System.out.println(search(num,target));
    }
    static int search(int[] num , int target){
        if(num.length==0){
            return -1 ;
        }
        for (int i = 1; i < 5; i++) {
            int element = num[i] ;
            if (element==target) {
                return i ;
                
            }
            
        }
        return - 1;
    }
}
