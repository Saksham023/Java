package devrev;

public class ques {
    public static void main(String[] args) {
        String s1 = "TimwekfcesubfTim";
        String s2 = "tim";
        System.out.println(func(s1, s2));
    }

    public static int func(String s1, String s2){
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();
        int size = s2.length();
        int ans = 0;

        for(int i=0; i<=(s1.length()-size); i++){
            String sub = s1.substring(i, i+size);
            if(sub.equals(s2)){
                System.out.println(s2);
                ans++;
            }
        }
        return ans;
    }
}
