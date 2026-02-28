package abcd;

public class Sum_of_Even_Numbers_After_Queries {
    public static void main(String[] args) {

    }

    public int[] sumEvenAfterQueries(int[] nums, int[][] queries) {
        int [] ans = new int[queries.length];
        int sum = even_sum(nums);
        for(int i=0; i< queries.length; i++){
            int temp = nums[queries[i][1]];
            nums[queries[i][1]] += queries[i][0];
            int num = nums[queries[i][1]];
            if(temp%2==0){
                sum -= temp;
            }
            if(num%2==0){
                sum += num;
            }
            ans[i] = sum;
        }
        return ans;
    }

    public int even_sum(int [] arr){
        int ans = 0;
        for(int n : arr){
            if(n%2==0){
                ans+=n;
            }
        }
        return ans;
    }
}
