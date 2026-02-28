package abcd;

public class Missing_Number {
    public static void main(String[] args) {

    }

    public int missingNumber(int[] nums) {
        boolean [] arr = new boolean[nums.length+1];
        for (int num : nums) {
            arr[num] = true;
        }
        for(int i=0; i<=nums.length; i++){
            if(!arr[i]){
                return i;
            }
        }
        return -1;
    }
}
