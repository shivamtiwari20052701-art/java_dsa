import java.util.Arrays;
public class SearchInArray {
    public static void main(String[] args){
        int[] arr={2,4,6,3,8,7};
       // int num=5;
        int num=3;
        int i ;
        for( i=0;i<arr.length;i++){
            if(arr[i]==num){
                System.out.print("the number is found at:"+i);
                break;
            }
            }
        if(i== arr.length){
            System.out.println("the number is not found");

        }
        }
    }

