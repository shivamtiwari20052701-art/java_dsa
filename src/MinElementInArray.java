import java.util.Scanner;
public class MinElementInArray {
    public static void main(String[] args){
        int[] arr={10,-9,12,45};
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println(min);
    }
}
