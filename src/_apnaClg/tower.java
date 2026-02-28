package _apnaClg;

public class tower {
    public static void main(String[] args) {
        int [] arr = {5,7,9,4,11};
        System.out.println(func(arr));
    }

    public static int func(int [] arr){
        int [] copy = new int[arr.length];
        for(int i=0; i<arr.length; i++){
            copy[i] = arr[i];
        }
        int inc = 0;
        for(int i=1; i<arr.length; i++){
            if(arr[i-1] > arr[i]){
                inc += (arr[i-1] - arr[i] + 1);
                arr[i] = arr[i-1] + 1;
            }
        }
        arr = copy;
        int dec = 0;
        for(int i=(arr.length-2); i>=0; i--){
            if(arr[i+1] > arr[i]){
                dec += (arr[i+1] - arr[i] + 1);
                arr[i] = arr[i+1] + 1;
            }
        }

        return Math.min(inc, dec);
    }
}
