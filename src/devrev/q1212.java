package devrev;

import java.awt.*;
import java.util.Vector;

public class q1212 {

    static int N = 100005;

    static int[] level = new int[N];
    static int LG = 20;

    static int[][] dp = new int[LG][N];

    static int[][] mx = new int[LG][N];

    static Vector<Vector<Point>> v = new Vector<Vector<Point>>();

    static int n = 0;

    static void dfs_lca(int a, int par, int lev)
    {
        dp[0][a] = par;
        level[a] = lev;
        for(int i = 0; i < v.get(a).size(); i++)
        {
            if (v.get(a).get(i).x == par)
                continue;
            mx[0][v.get(a).get(i).x] = v.get(a).get(i).y;

            dfs_lca(v.get(a).get(i).x, a, lev + 1);
        }
    }

    static void find_ancestor()
    {
        for(int i = 1; i < 16; i++)
        {
            for(int j = 1; j < n + 1; j++)
            {
                dp[i][j] = dp[i - 1][dp[i - 1][j]];
                mx[i][j] = Math.max(mx[i - 1][j], mx[i - 1][dp[i - 1][j]]);
            }
        }
    }

    static int getMax(int a, int b)
    {
        if (level[b] < level[a])
        {
            int temp = a;
            a = b;
            b = temp;
        }

        int ans = 0;

        int diff = level[b] - level[a];

        while (diff > 0)
        {
            int log = (int)(Math.log(diff) / Math.log(2));
            ans = Math.max(ans, mx[log][b]);

            b = dp[log][b];
            diff -= (1 << log);
        }

        while (a != b)
        {
            int i = (int)(Math.log(level[a]) / Math.log(2));

            while (i > 0 && dp[i][a] == dp[i][b])
            {
                i-=1;
            }

            ans = Math.max(ans, mx[i][a]);
            ans = Math.max(ans, mx[i][b]);

            a = dp[i][a];
            b = dp[i][b];
        }

        return ans;
    }

    static void compute_lca()
    {
        dfs_lca(1, 0, 0);
        find_ancestor();
    }

    public static int func(int n, int [][] arr){
        for(int i = 0; i < LG; i++)
        {
            for(int j = 0; j < N; j++)
            {
                dp[i][j] = 0;
                mx[i][j] = 0;
            }
        }

        for(int i = 0; i < N; i++)
        {
            v.add(new Vector<Point>());
        }

        for(int [] a : arr){
            v.get(a[0]).add(new Point(a[1], a[2]));
            v.get(a[1]).add(new Point(a[0], a[2]));
        }

        compute_lca();

        int ans = 0;
        for(int i=1; i<n; i++){
            for(int j=(i+1); j<=n; j++){
                int val = getMax(i,j);
                ans += val;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[][] queries
                = { { 3, 5 },
                { 2, 3 },
                { 2, 4 } };
        int q = 3;

        for (int i = 0; i < q; i++) {
            int max_edge = getMax(queries[i][0],
                    queries[i][1]);
            System.out.println(max_edge);
        }
    }
}
