package Array;

import java.util.*;
public class Arrays_kunalk {
    public static void main( String[] args) {
        //arrays:used to store collection of same type of datatypes
        //syntax
        //data_type[] variable_name= new datatype[size];
        //store 5 rollnumbers
        int[] rollnos = new int[5];
        //or directly
        int[] rollnos2 = {2, 3, 3, 5, 6};
        int[] ros; //declaration of arrays
        ros = new int[5];// initialisation: Actually here the object is being created in the heap memory
        //System.out.println(rollnos2[2]);
        //System.out.println(ros[0]);
        String[] arr= new String[4];
        System.out.println(arr[3]);
        //there are three ways to print elements of an array
        //1.System.out.println(Arrays.toString(arr));
        //2.for(int i=0;i<arr.length;i++){
        //sout(arr[i] + " ");}
        //3. for(int num:arr){ //for every element in a array print the elements
        //sout(arr[i]+" ");}//here num represents the elements in a array

        //array of objects
        Scanner in=new Scanner(System.in);
        String[] str=new String[4];
        for (int i=0;i< str.length;i++){
            str[i]= in.next();
        }


    }
}
