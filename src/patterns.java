import java.util.*;
public class patterns {
    public static void main(String[] args) {
//  pattern:1-->      int m=4;
//        int n=5;
//        for(int i=1; i<=m;i++){
//            for(int j=1; j<=n;j++){
//                if(i==1||j==1||i==m||j==n){
//                    System.out.print("*");
//                }
//                else{
//                    System.out.print(" ");
//                }
//            }
//            System.out.println("");
//        }
        //pattern 2
//        for(int i=1; i<=4;i++){
//            for(int j=1; j<=i; j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//        for(int i=4;i>=1;i--){
//          for(int j=1; j<=i;j++){
//              System.out.print("*");
//          }
//            System.out.println();
//        }
//1
//12
//123
//1234
//12345
//        for(int i=1; i<=5; i++){
//            for(int j=1; j<=i; j++) {
//                System.out.print(j);
//
//            }
//            System.out.println();
//        }
//          *
//         **
//        ***
//       ****
//        int n =4;
//for(int i=1; i<=n; i++){
//    for(int space=i; space<=n-1; space++){
//        System.out.print(" ");
//    }
//    for(int j=1; j<=i; j++){
//        System.out.print(  "*");
//    }
//    System.out.println();
//        }
//             12345
//             1234
//             123
//             12
//             1
//     for(int i=5; i>=1;i--){
//         for(int j=1; j<=i; j++){
//             System.out.print(j);
//         }
//         System.out.println();
//     }
//       1
//       2 3
//       4 5 6
//       7 8 9 1 0
//       11 12 13 14 15
//        int num=1;
//     for(int i=1; i<=5; i++){
//         for(int j=1;j<=i;j++){
//             System.out.print(num+ " ");
//             num++;
//
//         }
//         System.out.println();
//         }
//            1->(1,1)>1+1=2->even > 1
//            01
//            101
//            0101
//            10101
    for(int i=1; i<=5; i++){
        for(int j=1; j<=i;j++){
            int num=i+j;
            if(num%2==0){
                System.out.print("1 ");
            }else{
                System.out.print("0 ");
            }
        }
        System.out.println();
//    }----------------------------------------------------------------------------------------------------------------
        //pattern 10>butter fly pattern
//        int n = 5;
//        //for upper part
//        for (int i=1; i<=n;i++) {
//            //for first part
//            for (int j=1; j<= i; j++) {
//                System.out.print("*");
//            }
//
//
//            //for spaces
//            int space = 2 * (n - i);
//            for (int j = 1; j <= space; j++) {
//                System.out.print(" ");
//            }
//            //second part
//            for (int j = 1; j <= i; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//        //for lower half part
//        for (int i =n; i>=1; i--) {
//            //for first part
//            for (int j=1; j<= i; j++){
//                System.out.print("*");
//            }
//
//
//            //for spaces
//            int space = 2 * (n - i);
//            for (int j = 1; j <= space; j++) {
//                System.out.print(" ");
//            }
//            //second part
//            for (int j = 1; j <= i; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//-----------------------------------------------------------------------------------------------------------------
    //pattern 11>solid rhombus
//       int n=5;
//       for(int i=1;i<=n;i++){
//           //space
//           int space=n-i;
//           for(int j=1;j<=space;j++){
//               System.out.print(" ");
//           }
//           for(int j=1;j<=n;j++){
//               //star
//               System.out.print("*");
//           }
//           System.out.println();
//       }
       //-----------------------------------------------------------------------------------------------------------
    //pattern12-->piramid
//     int n=5;
//     for(int i=1;i<=n;i++){
//         //for space
//         for(int j=1;j<=n-i;j++){
//             System.out.print(" ");
//             }
//         //numbers->print row number,row number time
//         for(int j=1;j<=i;j++){
//             System.out.print(i+" ");
//         }
//         System.out.println();
//     }
        //-----------------------------------------------------------------------------------------------------------
//pattern13-->palindromic pattern
//        int n=5;
//        for(int i=1; i<=n;i++){
//            //spaces
//            for(int j=1;j<=n-i;j++){
//                System.out.print(" ");
//            }
//            //first half
//            for(int j=i;j>=1;j--){
//                System.out.print(j);
//            }
//            //second half
//            for(int j=2;j<=i;j++){
//                System.out.print(j);
//            }
//            System.out.println();
//
//----------------------------------------------------------------}
        //pattern14> diamond
//        int n=4;
//        for(int i=1;i<=n;i++){
//            //for space
//            for(int j=1;j<=n-i;j++){
//                System.out.print(" ");
//
//            }
//            //for stars
//            for(int j=1;j<=(2*i-1);j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//        //for lower half
//        for(int i=n;i>=1;i--){
//            //for space
//            for(int j=1;j<=(n-i);j++){
//                System.out.print(" ");
//
//            }
//            //for stars
//            for(int j=1;j<=(2*i-1);j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//--------------------------------------------------------------------------------------------------------------------
    }

}}
