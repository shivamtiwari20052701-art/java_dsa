import java.util.*;
public class PassingArrayMethods {
    public static void  main(String[] args){
        int[] x={4,23,45,26};
        System.out.println(x[3]);
        change(x);
        System.out.println(x[3]);
    }
        public static void change(int[] y){//here we used pass by reference method.
            y[3]=50;
        }



}
