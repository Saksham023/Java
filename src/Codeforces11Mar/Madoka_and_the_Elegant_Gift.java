package Codeforces11Mar;

import java.util.Scanner;

public class Madoka_and_the_Elegant_Gift {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int m = sc.nextInt();
            int [][] arr = new int[n][m];
            boolean [][] arr1 = new boolean[n][m];

            for(int i=0; i<n; i++){
                String str = sc.next();
                for(int j=0; j<m; j++){
                    arr[i][j] = Integer.parseInt(String.valueOf(str.charAt(j)));
                }
            }
            boolean br = false;
            for(int i=0; i<n; i++){
                for(int j=0; j<m; j++){
                    if(arr[i][j] == 1 && !arr1[i][j]){
                        index abc = func(arr, i, j, arr1);
//                        System.out.println("done");
//                        System.out.println(abc.sr + " " + abc.sc + " " + abc.er + " " + abc.ec);
//                        System.out.println("done");
                        if(!func1(arr, abc)){
                            br = true;
                            System.out.println("NO");
                        }
                    }
                    if(br){
                        break;
                    }
                }
                if(br){
                    break;
                }
            }
            if(br){
                continue;
            }
            System.out.println("YES");
        }
    }

    public static boolean func1(int [][] arr, index cl){
        int sir;
        if(cl.sr > 0){
            sir = cl.sr -1;
        }
        else{
            sir = cl.sr;
        }

        int sic = cl.sc;

        if(sir != cl.sr){
            for(int i=0; i<(cl.ec-cl.sc+1); i++){
                if(arr[sir][sic+i] == 1){
                    return false;
                }
            }
        }

        sir = cl.sr;
        if(cl.ec == arr[0].length-1){
            sic = cl.ec;
        }
        else{
            sic = cl.ec + 1;
        }
        if(sic != cl.ec){
            for(int i=0; i<(cl.er-cl.sr+1); i++){
                if(arr[sir+i][sic] == 1){
                    return false;
                }
            }
        }

        if(cl.er == arr.length-1){
            sir = cl.er;
        }
        else{
            sir = cl.er + 1;
        }
        sic = cl.ec;
        if(sir != cl.er){
            for(int i=0; i<(cl.ec-cl.sc+1); i++){
                if(arr[sir][sic-i] == 1){
                    return false;
                }
            }
        }

        sir = cl.er;
        if(cl.sc > 0){
            sic = cl.sc - 1;
        }
        else{
            sic = cl.sc;
        }
        if(sic != cl.sc){
            for(int i=0; i<(cl.er-cl.sr+1); i++){
                if(arr[sir-i][sic] == 1){
                    return false;
                }
            }
        }
        return true;
    }

    public static index func(int[][] arr, int i, int j, boolean [][] arr1){
        index cl = new index();
        cl.sr = i;
        cl.sc = j;

        int x = j;
        while(x<arr[0].length && arr[i][x] == 1){
            arr1[i][x] = true;
            x++;
        }
        cl.ec = x-1;

        for(int z=i+1; z<arr.length; z++){
            for(int a = j; a<x; a++){
                if(arr[z][a] == 0){
                    cl.er = z-1;
                    return cl;
                }
            }
            for(int a = j; a<x; a++){
                if(arr[z][a] == 1){
                    arr1[z][a] = true;
                }
            }
        }
        cl.er = arr.length-1;
        return cl;
    }

    public static class index{
        int sr;
        int er;
        int sc;
        int ec;
    }
}
