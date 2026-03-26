import java.util.Arrays;
public class ProductOfArray {
    public static void main(String[] args){
        int[] arr={3,4,6,7,9,8};
        int mul=1;
        for(int i=0;i<arr.length;i++){
            mul=arr[i]*mul;
        }
        System.out.println("the product is "+mul);
       }
    }

