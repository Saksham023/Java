package abcd;

import java.util.ArrayList;

public class Maximum_Swap {
    public static void main(String[] args) {

    }

    public int maximumSwap(int num) {
        ArrayList<Integer> list = new ArrayList<>();
        int temp = num;
        while(num > 0){
            int last = num%10;
            list.add(0, last);
            num /= 10;
        }

        int si = -1, ei =-1;

        for(int i=0; i<list.size()-1; i++){
            boolean br = false;
            int t = list.get(i);
            for(int j=(i+1); j<list.size(); j++){
                if(list.get(j) > list.get(i)){
                    if(list.get(j) >= t){
                        t = list.get(j);
                        si = i;
                        ei = j;
                        br = true;
                    }
                }
            }
            if(br){
                break;
            }
        }

        System.out.println(si+" "+ei);

        if(ei==-1){
            return temp;
        }
        else{
            int ans = 0;
            for(int i=0; i<list.size(); i++){
                ans *= 10;
                if(i==si){
                    ans += list.get(ei);
                }
                else if(i==ei){
                    ans += list.get(si);
                }
                else{
                    ans += list.get(i);
                }
            }
            return ans;
        }
    }
}
