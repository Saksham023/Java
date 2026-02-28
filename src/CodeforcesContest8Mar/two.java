package CodeforcesContest8Mar;

import java.util.Scanner;

public class two {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for(int x=0; x<t; x++){
            int l = sc.nextInt();
            int h = sc.nextInt();
            int a = sc.nextInt();

            if(l/a == h/a){
                int temp = h/a + h%a;
                System.out.println(temp);
            }
            else{
                int di = h/a;
                int a1 = h/a + h%a;
                int h1 = (di)*a - 1;
                int a2 = h1/a + h1%a;
                System.out.println(Math.max(a1, a2));
            }
        }
    }
}