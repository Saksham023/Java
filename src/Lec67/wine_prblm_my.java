package Lec67;

public class wine_prblm_my {
    public static void main(String[] args) {
        int wine[] = { 2, 3, 5, 1, 4};
        pair p = func(wine, 0, wine.length-1, 1, "");
        System.out.println(p.profit);
        System.out.println(p.str);
        System.out.println(iterative(wine));
    }

    //        https://www.geeksforgeeks.org/maximum-profit-sale-wines/

    public static int iterative(int [] arr){
        int [][] dp = new int[arr.length][arr.length];
        int year = arr.length;
        int i=0, j=0;
        while(i<arr.length && j<arr.length){
            dp[i][j] = year*arr[i];
            i++;
            j++;
        }

        for(int col=1; col<arr.length; col++){
            i = 0;
            j = col;

            while(i<arr.length && j<arr.length){
                int ye = year + i - j;
                int beg = ye * arr[i] + dp[i+1][j];
                int end = ye * arr[j] + dp[i][j-1];

                dp[i][j] = Math.max(beg, end);

                i++;
                j++;
            }
        }

//        for(int x=0; x<dp.length; x++){
//            for(int y=0; y<dp.length; y++){
//                System.out.print(dp[x][y] + " ");
//            }
//            System.out.println();
//        }

        return dp[0][arr.length-1];
    }

    public static pair func(int [] arr, int si, int ei, int year, String str){
        if(si > ei){
            pair temp = new pair();
            temp.str = str;
            temp.profit = 0;
            return temp;
        }

        pair p1 = func(arr, si+1, ei, year+1, str+"beg ");
        pair p2 = func(arr, si, ei-1, year+1, str + "end ");

        p1.profit = arr[si]*year + p1.profit;
        p2.profit = arr[ei]*year + p2.profit;

        if(p1.profit >= p2.profit){
            return p1;
        }
        else{
            return p2;
        }
    }

    public static class pair{
        int profit;
        String str;
    }


}
