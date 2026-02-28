package abcd;

public class Peak_Index_in_a_Mountain_Array {
    public static void main(String[] args) {
        func();
    }

    public int peakIndexInMountainArray(int[] arr) {
        int si = 0;
        int ei = arr.length;
        while(si<=ei){
            int mid = (si+ei)/2;
            if(arr[mid] > arr[mid+1] && arr[mid] > arr[mid-1]){
                return mid;
            }

            else if(mid > 0 && arr[mid] < arr[mid-1]){
                ei = mid-1;
            }

            else if(mid < (arr.length-1) && arr[mid] < arr[mid+1]){
                si = mid+1;
            }
        }
        return 0;
    }

    public static int func(){
        int [] arr = {2,4,6,8,10};
        int tar = 12;

        int si = 0;
        int ei = arr.length-1;
        while(si<=ei){
            int mid = (si+ei)/2;

            if(arr[mid] == tar){
                return mid;
            }

            else if(arr[mid] > tar){
                ei = mid-1;
            }

            else{
                si = mid+1;
            }
        }
        System.out.println(si);
        System.out.println(ei);
        return 0;
    }
}
