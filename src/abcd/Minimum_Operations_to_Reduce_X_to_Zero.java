package abcd;

public class Minimum_Operations_to_Reduce_X_to_Zero {
    public static void main(String[] args) {

    }

    public int minOperations(int[] nums, int x) {
        int si = 0;
        int ei = 0;

        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        int find = sum - x;
        int ans = -1;
        int temp = 0;
        while (ei < nums.length){
//            System.out.println(si+"   "+ei+"    "+temp);

            temp += nums[ei];
            while (temp > find && si<=ei){
                temp -= nums[si];
                si++;
            }

            if(temp == find){
                ans = Math.max(ans, ei-si+1);
            }

            ei++;
        }
        if(ans == -1){
            return -1;
        }

        return nums.length - ans;
    }
}
