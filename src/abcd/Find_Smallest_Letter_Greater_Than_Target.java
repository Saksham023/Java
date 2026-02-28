package abcd;

public class Find_Smallest_Letter_Greater_Than_Target {
    public static void main(String[] args) {
        System.out.println(nextGreatestLetter(new char[]{'c', 'f', 'j'}, 'c'));
    }

    public static char nextGreatestLetter(char[] letters, char target) {
        int start = 0;
        int end = letters.length-1;

        while(start<=end){
            int mid = (end+start)/2;
            System.out.println("Mid = "+mid);

            if(letters[mid]>target){
                end=mid-1;
                System.out.println("End = "+end);
            }else{
                start=mid+1;
                System.out.println("Start = "+start);
            }
        }
        return letters[start%letters.length];
    }

//    public static char nextGreatestLetter(char[] letters, char target) {
//        char [] arr1 = new char[letters.length];
//        int j = 0;
//        for(int i=0; i<letters.length; i++){
//            if(i<(letters.length-1) && letters[i] == letters[i+1]){
//                continue;
//            }
//            arr1[j] = letters[i];
//            j++;
//        }
//        char [] arr = new char[j];
//        for(int i=0; i<j; i++){
//            arr[i] = arr1[i];
//        }
//        for(int i=0; i<arr.length; i++){
//            System.out.println(arr[i]);
//        }
//        int si = 0;
//        int ei = arr.length-1;
//
//        while(si <= ei){
//            int mid = (si+ei)/2;
//
//            if(arr[mid] == target){
//                if(mid == arr.length-1){
//                    return arr[0];
//                }
//                return arr[mid+1];
//            }
//
//            else if(arr[mid] > target){
//                ei = mid-1;
//            }
//
//            else{
//                si = mid+1;
//            }
//        }
//        if(si>=arr.length){
//            return arr[0];
//        }
//        return arr[si];
//    }
}
