package CollectionAPIFramework.StreamAPI;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class Sample {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4,5,7,3,2,6);
        System.out.println(nums);

        int sum = 0;
        for(int n : nums)
        {
            if(n%2 == 0)
            {
                n = n * 2;
                sum = sum + n;
            }
        }
        System.out.println(sum);


        nums.forEach(n -> System.out.println(n));
    }

}
