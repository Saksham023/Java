package abcd;

public class Count_and_Say {
    public static void main(String[] args) {
        System.out.println(countAndSay(4));
    }

    public static String countAndSay(int n) {

        if(n==1){
            return "1";
        }
        String pre = countAndSay(n-1);
        StringBuilder ans = new StringBuilder();
        System.out.println(pre);
        char pc = pre.charAt(0);
        int count = 0;
        char cc = 0;
        for(int i=0; i<pre.length(); i++){
            cc = pre.charAt(i);
            if(cc == pc){
                count++;
            }
            else{
                ans.append(count);
                ans.append(pc);
                count = 1;
                pc = cc;
            }
        }
        ans.append(count);
        ans.append(cc);
        return ans.toString();
    }
}
