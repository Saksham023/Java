package Hackathon2;
import java.util.Scanner;

public class third {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        for(int i=0; i<a; i++) {
            int temp = sc.nextInt();
            System.out.println(func(temp));
        }
    }

    public static int func(int num) {
        int c = 0;
        while (num > 0) {
            num = (num & (num - 1));
            c++;
        }
        return c;
    }
}