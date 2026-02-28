package Lec69;

public class test {
    public static void main(String[] args) {
        patternPrint(4);
    }

    public static void patternPrint(int num)
    {
        int print=1;
        for(int i=0;i<num;i++)
        {
            for(int j=0;j<=i;j++)
            {
                System.out.print(print+" ");
            }
            System.out.println();
        }
    }
}
