package Lec42;

public class Method_overloading {
    public static void main(String[] args) {
//        System.out.println(add(5.00f,999l));
        System.out.println(add(1,2,3,4));
    }


    public static int add(int a, int b){
        System.out.println("1");
        return a+b;
    }

    public static int add(float a, int b){
        System.out.println("2");
        return (int)(a+b);
    }

    public static int add(float a, long b){
        System.out.println("3");
        return (int)(a+b);
    }

    public static int add(int ...arg){
        int ans = 0;
        for (int i = 0; i < arg.length; i++) {
            ans += arg[i];
        }

        return ans;
    }


}
