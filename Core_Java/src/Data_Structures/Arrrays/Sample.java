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


        // DRAWBACKS OF ARRAY
        /*
        1.Array is an object , and takes space in heap , takes out contagious memory
        2. Everytime searching , it will traverse through all the way from start
        3. It is fast
        4. Can be used to store multiple values
        5. Can throw ArrayIndexOutOfBoundsException
         */
    }
}
