package LVLUP.Lec1;

public class Median_of_Two_Sorted_Arrays {
    public static void main(String[] args) {

    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int size1 = nums1.length;
        int size2 = nums2.length;

        if((size1+size2) % 2 != 0){
            int count = (size1+size2+1)/2;

            int i=0, j=0;
            int temp = 0;
            int buffer = 0;

            while (i<nums1.length && j<nums2.length){
                if(nums1[i] <= nums2[j]){
                    buffer = nums1[i];
                    i++;
                    temp++;
                }
                else{
                    buffer = nums2[j];
                    j++;
                    temp++;
                }

                if(temp == count){
                    return buffer;
                }
            }

            while(i<nums1.length){
                buffer = nums1[i];
                i++;
                temp++;

                if(temp == count){
                    return buffer;
                }
            }

            while(j<nums2.length){
                buffer = nums2[j];
                j++;
                temp++;

                if(temp==count){
                    return buffer;
                }
            }
        }


        else{
            int count = (size1+size2)/2 + 1;

            int i=0, j=0;
            int temp = 0;
            int buffer1 = 0;
            int buffer2 = 0;

            while (i<nums1.length && j<nums2.length){
                buffer1 = buffer2;

                if(nums1[i] <= nums2[j]){
                    buffer2 = nums1[i];
                    i++;
                    temp++;
                }
                else{
                    buffer2 = nums2[j];
                    j++;
                    temp++;
                }

                if(temp == count){
                    return (double) ((buffer1+buffer2))/2;
                }
            }

            while (i<nums1.length){
                buffer1 = buffer2;

                buffer2 = nums1[i];
                i++;
                temp++;

                if(temp == count){
                    return (double) ((buffer1+buffer2))/2;
                }
            }

            while (j<nums2.length){
                buffer1 = buffer2;

                buffer2 = nums2[j];
                j++;
                temp++;

                if(temp == count){
                    return (double) ((buffer1+buffer2))/2;
                }
            }
        }

        return -1;
    }
}
