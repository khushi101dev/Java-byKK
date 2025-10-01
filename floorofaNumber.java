public class floorofaNumber {
    public static void main(String[] args) {
        
    
      int[]  arr={ 2, 3,5,9,14,16,18};
      int target= 15 ;
      int ans=floorofaNumber(arr ,  target);
      System.out.println(ans);
    }
    static int floorofaNumber(int[] arr, int target){
        int start =0;
        int end = arr.length-1;
        while(start<=end){
        int mid=start +(end -start)/2 ;
        if(target> arr[mid]){
            start=mid+1 ;
        }
        else if(target<arr[mid]){
            end = mid -1 ;
        }
        else{
            return arr[mid] ;
        }

    }
return (end >=0) ? arr[end] : Integer.MIN_VALUE ;
}


}



