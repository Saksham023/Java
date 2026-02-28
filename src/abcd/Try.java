package abcd;

import java.util.Scanner;

public class Try {
    public void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String wrong = sc.next();
        String right = sc.next();

        int i = 0;
        int j = 0;
        int idxB = -1;
        int ans = 0;


        while(i<wrong.length() && j<right.length()){
            if(wrong.charAt(i) == 'B'){
                idxB = i;
            }

            if(wrong.charAt(i) == right.charAt(j)) {
                i++;
                j++;
                if(i!=j){
                    ans++;
                }
            }
            else if(wrong.charAt(i) == 'A'){
                System.out.println("-1");
            }
            else if(right.charAt(j) == 'A'){
                if(wrong.charAt(i) == 'B'){
                    System.out.println("-1");
                }
                else{
                    i++;
                }
            }
        }

        System.out.println(ans);
    }
}
