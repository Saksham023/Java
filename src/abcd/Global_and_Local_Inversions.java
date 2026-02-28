package abcd;

public class Global_and_Local_Inversions {
    public static void main(String[] args) {

    }

    public boolean isIdealPermutation(int[] nums) {
        if(nums.length ==1 || nums.length==2){
            return true;
        }
        int local = 0;
        for(int i=0; i<nums.length-1; i++){
            if(nums[i] > nums[i+1]){
                local++;
            }
        }
        if(local==0){
            return true;
        }
        int inc = 0;
        int dec = 0;

        for(int i=0; i<nums.length-1; i++){
            if(nums[i+1] > nums[i]){
                inc++;
            }
            else{
                dec++;
            }
            if(inc > dec){
                return false;
            }
        }
        return true;
    }



    // TLE
//    public boolean isIdealPermutation(int[] nums) {
//        int global = 0;
//        for(int i=0; i<nums.length-1; i++){
//            for(int j=(i+1); j<nums.length; j++){
//                if(nums[j] < nums[i]){
//                    global++;
//                }
//            }
//        }
//        int local = 0;
//        for(int i=0; i<nums.length-1; i++){
//            if(nums[i] > nums[i+1]){
//                local++;
//            }
//        }
//        System.out.println(global);
//        System.out.println(local);
//        return global==local;
//    }
}
