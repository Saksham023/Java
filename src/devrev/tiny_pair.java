package devrev;

public class tiny_pair {
    public static void main(String[] args) {
        int [] a = {1,2,3};
        int [] b = {1,2,3};

        System.out.println(func(a, b, 31));
    }

    public static int func(int [] a, int [] b, int k){
        int ans = 0;

        for(int i=0; i<a.length; i++){
            String sb = String.valueOf(a[i]) + b[b.length - 1 - i];
            int val = Integer.parseInt(sb);
            System.out.println(val);
            if(val < k){
                ans++;
            }
        }

        return ans;
    }
}
