package Lec27;

public class lexico_test {
    public static void main(String[] args) {
        func(0,10);
    }

    public static void func(int curr, int end){
        if(curr > end){
            return;
        }
        System.out.print(curr+"  ");
        int i = 0;
        if(curr==0){
            i=1;
        }

        for(; i<=9; i++){
            func(10*curr + i, end);
        }
    }
}
