package Array;

import java.util.Scanner;
public class exercise1 {
    //Q:1>take three numbers from the user and print their average.
//    public static float PrintAverage(int a, int b, int c){
//        float average=((a+b+c)/3);
//        return average;
//    }
    //Write a function to print the sum of all odd numbers from 1 to n.
//    public static int oddsum(int n){
//        int sum=0;
//        for(int i=1;i<=n;i++){
//           if(i%2!=0){
//               sum+=i;
//
//           }
//        }
//    return sum;
//
//    }--------------------------------------------------------------------
    //Q3>Write a function which takes in 2 numbers and returns the greater of those two.
//    public static void PrintGreater(int a, int b){
//        if(a>b){
//            System.out.println("print a is greater");
//        }else{
//            System.out.println("b is greater");
//        }
//    }-------------------------------------------------------
    //Q4>Write a function that takes in the radius as input and returns the circumference of a circle.
//    public static double PrintCirmofcircle(int r){
//        double result=2*3.14*r;
//        return result;
//    }-------------------------------------------------------------
    //Q5>Write a function that takes in age as input and returns if that person is eligible to vote or not. A person of age > 18 is eligible to vote.
// public static void Printvoteage(int age){
//     if(age>=18){
//         System.out.println("can vote");
//     }else{
//         System.out.println("not eligible to vote");
//     }
// }-------------------------------------------------------------------------
    //Q8>Two numbers are entered by the user, x and n.
    // Write a function to find the value of one number raised to the power of another i.e. xn.
//    public static int PrintPower(int x,int n){
//      int result=1;
//      for(int i=1;i<=n;i++){
//          result=result*x;
//      }
//      return result;
//    }----------------------------------------------------------------
    //Write a function that calculates the Greatest Common Divisor of 2 numbers. (BONUS)
//    public static int GCD(int a,int b){
//        int gcd=1;
//     for(int i=1;i<=a && i<=b;i++){
//         if(a%i==0 && b%i==0){
//             gcd=i;
//         }
//     }
//     return gcd;
//    }------------------------------------------------------------------------------------------



    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
//        System.out.println("enter the value of a and b :");
//        int a=sc.nextInt();
//        int b=sc.nextInt();
//        int c=sc.nextInt();
//        PrintAverage(a,b,c);
//        System.out.println(PrintAverage(a,b,c));-------------------------------
//        System.out.println("enter the value of n");
//        int n=sc.nextInt();
//        oddsum(n);
//        System.out.println(oddsum(n));
//        PrintGreater(a,b);
//        System.out.println("enter the value of radius");
//        int r=sc.nextInt();
        //PrintCirmofcircle(r);
//        System.out.println(PrintCirmofcircle(r));
//        System.out.println("Enter your age ");
//        int age=sc.nextInt();
//        Printvoteage(age);
       // Write an infinite loop using do while condition
//        do {
//
//            System.out.println("LOVE YOU SHIVAM");
//
//        }while (true);---------------------------------------------------------------------------------------
        //Q7:Write a program to enter the numbers till the user wants and at the end it should display
        // the count of positive, negative and zeros entered.
//        System.out.println("enter the numbers you want to display");
//        int n= sc.nextInt();
//        int p=0;
//        int neg=0;
//        int zero=0;
//        for(int i=1;i<=n;i++){
//            System.out.println("enter number");
//            int N= sc.nextInt();
//            if(N>0){
//                p++;
//            } else if (N<0) {
//                neg++;
//
//            } else if (N==0) {
//                zero++;
//
//            }
//        }
//        System.out.println("total positive numbers are " +p);
//        System.out.println("total negative numbers are" +neg);
//        System.out.println("total number of zeros are" +zero);----------------------------------------------------------
//            int x=sc.nextInt();
//        System.out.println("enter the value of n");
//        int n=sc.nextInt();System.out.println("enter the value of x");
//
//        System.out.println(PrintPower(x,n));
        //---------------------------------------------------------------------------------
//        System.out.println("enter the value of a ");
//        int a=sc.nextInt();
//        System.out.println("enter the value of b");
//        int b=sc.nextInt();
//        System.out.println(GCD(a,b));-----------------------------------------------
        //Q10:->Write a program to print Fibonacci series of n terms where n is input by user :
        //0 1 1 2 3 5 8 13 21 .....
        //In the Fibonacci series, a number is the sum of the previous 2 numbers that came before it.
        //(BONUS)
        System.out.println("enter the number upto to you want to calculate the series:");
        int n= sc.nextInt();
        int a=0;
        int b=1;
        for(int i=0;i<=n;i++){
            System.out.println(a+ " ");
            int c=a+b;//for next number
            a=b;
            b=c;
        }


    }
}
