import java.util.*;
import java.util.Arrays;

public class ShallowCopyDeepCopy {
    public static void main(String[] args){
        int a=4;//ye 4 bytes leta hai
        int[] arr={4,7,10,24,30};//4*5=20 bytes
        int[] x=arr;//here x is the shallow copy of arr
        //dusre variable k naam se main vairable me changes kar skte hai shallow copy ki help se.
//        x[2]=12;
//        System.out.println(arr[2]);
        //here changes will apply on both places.
        //-----------------------------------------------------------------
        //DeepCopy:-iske andar main variable me koi change nhi aata hai.
         int[] deep= Arrays.copyOf(arr,arr.length);//this is syntax of deep copy
        deep[0]=100;
        System.out.println(arr[0]);
        System.out.println(deep[0]);
    }
}
