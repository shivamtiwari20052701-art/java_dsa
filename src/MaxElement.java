import java.util.*;
import java.util.Arrays;

public class MaxElement {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int s[]={4,12,45,25,98,46};
//        int max=s[0];
//        //int max=Integer.MIN_VALUE;//we can also use this
//        for(int i=0;i<s.length;i++){
//            if(s[i]<max){
//                max=s[i];
//            }
//        }
//        System.out.println(max);
        //---------------------------------------------------------------for min. element
        int s[]={4,12,45,25,98,46};
        int min=s[0];
        //int max=Integer.MAX_VALUE;//we can also use this
        for(int i=0;i<s.length;i++){
            if(s[i]<min){
                min=s[i];
            }
        }
        System.out.println(min);
    }
}
