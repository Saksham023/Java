package Lec27;

public class tower_test {
    public static void main(String[] args) {
        func(3, "T1", "T2", "T3");
    }

    public static void func(int n, String src, String des, String help){
        if(n==0){
            return;
        }

        func(n-1, src, help, des);
        System.out.println(n+"th disk moved from "+src+" to "+des);
        func(n-1, help, des, src);
    }
}
