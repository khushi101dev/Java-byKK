public class OrderAgnosticBS {
    public static void main(String[] args) {
        int []arr ={ -18,-12,-4,0,2,3,5,6,7,9,12,89};
        int target =7;
        int ans= orderAgnosticBS(arr, target);
        System.out.println(ans);
    } 
    static int orderAgnosticBS(int[] arr, int target){
    int start =0;
    int end=arr.length -1 ;
    // array is sorted in ascending or descending order ?
    boolean isAsc= arr[start]<arr[end] ;
    
    while(start<=end){
        int mid= start+(end-start)/2 ;
        if(arr[mid]==target){
            return mid ;
        }else{ 
        if(isAsc){ 
        if (target<arr[mid]){
            end=mid-1;
        }else {
            start=mid+1;
        }
        else{
            if(target>arr[mid]){
                end =mid-1;
            }else {
                start =mid+1;
            }
        }
    }
}
    }
return -1 ;
    }
}
