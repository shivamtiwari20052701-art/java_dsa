package Array;

import java.util.Scanner;
public class Arrays {
    public static void main(String[] args){
       // int[] marks= new int[3];
        //int marks[]= new int[3];
//        marks[0]=90;
//        marks[1]=85;
//        marks[2]=95;
//        System.out.println(marks[0]);
//        System.out.println(marks[1]);
//        System.out.println(marks[2]);
//        for(int i=0;i<3;i++){
//            System.out.println(marks[i]);
//        }
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();//for size of array
        int numbers[]=new int[size];//for elements in array
        //for input loop
        System.out.println("enter the elements");
        for(int i=0;i<size;i++){
            numbers[i]= sc.nextInt();
        }
        //System.out.println("enter the element you want to search from the array");
       // int x= sc.nextInt();
        //for output
        System.out.println("entered elements are");
        for(int j=0;j<numbers.length;j++){
            System.out.println(numbers[j]+" ");

            }


         System.out.println("enter the element you want to search from the array");
         int x=sc.nextInt();
        //for searching
        for(int j=0;j<numbers.length;j++){
           // System.out.print(numbers[j]+" ");
            if(numbers[j]==x){
                System.out.print("\nNumber found at index: " + j);
            }

        }
    }

}
