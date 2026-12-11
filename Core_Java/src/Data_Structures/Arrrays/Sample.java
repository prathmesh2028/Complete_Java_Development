package Data_Structures.Arrrays;

import java.util.Arrays;

public class Sample {
    public static void main(String[] args)
    {
//        arrays contains fixed and contigious memory allocation
        // array declaration
        int arr[];

        //array initialization
        int num1[] = new int[5];


        int num[] = {5,6,7,2,4,5,12,623,1};
        num[0] = 6;
//        System.out.println(num[0]);
//        System.out.println(num[1]);
//        System.out.println(num[2]);
//        System.out.println(num[3]);
//        System.out.println(num[4]);
        for(int i = 0 ; i < num.length ; i++)
        {
            System.out.print(num[i] + " ");
        }

        System.out.println();

        System.out.println(Arrays.toString(num));
    }
}
