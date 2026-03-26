

import java.util.Arrays;
public class SortArrayBuiltIn {
    public static void main(String[] args){
        //sort:-ascending order
      int[] arr={4,-4,2,3,8,6};
//        print(arr);
//        Arrays.sort(arr);
//        print(arr);
        //Ques:-multiply odd indexed elements by 5 and even indexed element by 10
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
                arr[i]+=10;
                System.out.print (arr[i]+" ");

            }else{
                arr[i]*=2;
                System.out.print(arr[i]+" ");
            }
        }

    }
//    public static void print(int[] arr){
//        for(int i=0;i<arr.length;i++){
//            System.out.print(arr[i]+" ");
//
//        }
//        System.out.println();
//
//    }
    //Ques:-multiply odd indexed elements by 5 and even indexed element by 10



}
