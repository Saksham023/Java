package CodeforcesContest8Mar;

import java.util.ArrayList;
import java.util.Scanner;

public class one {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int x=0; x<t; x++){
            String str = sc.next();
            char ch = sc.next().charAt(0);
            if(str.indexOf(ch) == -1){
                System.out.println("NO");
                continue;
            }
            boolean a = true;
//            ArrayList<Integer> list = new ArrayList<>();
            for(int i=0; i<str.length(); i++){
                if(str.charAt(i) == ch){
                    if(i%2 == 0){
                        System.out.println("YES");
                        a = false;
                        break;
                    }
                }
            }
            if(a){
                System.out.println("NO");
            }
        }
    }
}
