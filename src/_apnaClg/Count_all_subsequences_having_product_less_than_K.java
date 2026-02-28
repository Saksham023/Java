package _apnaClg;

public class Count_all_subsequences_having_product_less_than_K {
    public static void main(String[] args) {
        int [] arr = {4,8,7,2};
        ans = 0;
        func(arr, 0, 0, 50);
        System.out.println(ans);
    }
    static int ans = 0;
    public static void func(int [] arr, int idx, int curr, int k){
        if(idx==arr.length){
            return;
        }

        if(curr>0 && curr<=k){
//            System.out.println(curr);
            ans++;
        }

        func(arr, idx+1, curr, k);
        if(curr==0){
            curr = arr[idx];
        }
        else{
            curr *= arr[idx];
        }
        func(arr, idx+1, curr, k);
    }
}
