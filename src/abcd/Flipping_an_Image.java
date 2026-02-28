package abcd;

public class Flipping_an_Image {
    public static void main(String[] args) {

    }

    public int[][] flipAndInvertImage(int[][] image) {
        for(int [] arr : image){
            change(arr);
            flip(arr);
        }

        return image;
    }

    public void change(int [] arr){
        for(int i=0; i<arr.length; i++){
            if(arr[i] == 1){
                arr[i] = 0;
            }
            else{
                arr[i] = 1;
            }
        }
    }

    public void flip(int [] arr){
        int n = arr.length;
        for(int i=0; i<(n/2); i++){
            int temp = arr[i];
            arr[i] = arr[n-i-1];
            arr[n-i-1] = temp;
        }
    }
}
