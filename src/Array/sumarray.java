package Array;

import java.util.*;
public class sumarray {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the size of array:");
        int n= sc.nextInt();
        System.out.println("enter the array elements:");
        int[] s= new int[n];
        for(int i=0;i<n;i++){
            s[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<s.length;i++){
            sum+=s[i];

        }
        System.out.println(sum);
        int mul=1;
        for(int i=0;i<s.length;i++){
            mul*=s[i];
        }
        System.out.println(mul);

    }
}
