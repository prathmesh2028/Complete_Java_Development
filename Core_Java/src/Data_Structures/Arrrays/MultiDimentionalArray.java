package Data_Structures.Arrrays;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MultiDimentionalArray {
    public static void main(String[] args) {
//        int num[][][] = new int[3][3][3];
//        int arr[][] = new int[3][4];
//        for(int i = 0 ; i < 3 ; i++)
//        {
//            for(int j = 0 ; j < 4 ; j++)
//            {
//                arr[i][j] = j;
//            }
//        }
//        for(int[] i:arr)
//        {
//            for(int j:i)
//            {
//                System.out.print(j + " ");
//            }
//            System.out.println();
//        }


        int random = 0;


        int[][] num = new int[3][4];

        for(int i = 0 ; i < num.length ; i++)
        {
            for(int j = 0 ; j < num[i].length ; j++)
            {
                num[i][j] = (int)(Math.random()*10);
            }
        }

//        for(int i = 0 ; i < num.length ; i++)
//        {
//            for(int j = 0 ; j < num[i].length ; j++)
//            {
//                System.out.print(num[i][j] + " ");
//            }
//            System.out.println();
//        }


        // enhanced for loop here
        // works as same as simple printing array
        for(int[] arr : num)
        {
            for(int i : arr)
            {
                System.out.print(i + " ");
            }
            System.out.println();
        }



    }
}
