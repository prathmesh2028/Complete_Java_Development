package Data_Structures.Arrrays;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MultiDimentionalArray {
    public static void main(String[] args) {
        int num[][][] = new int[3][3][3];
        int arr[][] = new int[3][4];
        for(int i = 0 ; i < 3 ; i++)
        {
            for(int j = 0 ; j < 4 ; j++)
            {
                arr[i][j] = j;
            }
        }
        for(int[] i:arr)
        {
            for(int j:i)
            {
                System.out.print(j + " ");
            }
            System.out.println();
        }



    }
}
