package Data_Structures.ArrayLists;

import java.util.ArrayList;

public class Sample {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = 0 ;i < 199 ; i++)
        {
            arr.add(i);
        }
        System.out.println(arr);
        System.out.println(arr.get(44));
        arr.set(44 , 49);
        System.out.println("\n" + arr.get(44));
        System.out.println(arr.size());
        arr.ensureCapacity(1000);
        System.out.println(arr.size());
        arr.add(100);
        arr.add(0,100);
        System.out.println(arr);

        // reversing an arraylist
        int i = 0 , j = arr.size()-1;
        while(i <= j)
        {
            int temp = arr.get(i);
            arr.set(temp , arr.get(j));

            i++;
            j--;
        }
        System.out.println(arr);
    }
}
