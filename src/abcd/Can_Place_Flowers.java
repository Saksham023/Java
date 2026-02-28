package abcd;

public class Can_Place_Flowers {
    public static void main(String[] args) {

    }

    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int max = 0;
        for(int i=0; i<flowerbed.length; i++){
            if(flowerbed[i] == 1){
                i++;
            }
            else{
                if(i==flowerbed.length-1 || flowerbed[i+1] == 0){
                    max++;
                    i++;
                }
            }
        }
        return n<=max;
    }
}
