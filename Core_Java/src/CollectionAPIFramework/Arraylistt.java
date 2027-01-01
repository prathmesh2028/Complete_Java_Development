package CollectionAPIFramework;


import java.util.ArrayList;
import java.util.Collection;

public class Arraylistt {
    public static void main() {
        Collection nums = new ArrayList();
        nums.add(12); nums.add(13); nums.add("324");nums.add("");nums.add("Prathmesh Hanumant Badhe");
        System.out.println(nums);

        for(Object n: nums) System.out.println(n);


    }
}
