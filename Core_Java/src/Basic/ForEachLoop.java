package Basic;

import java.util.Arrays;

public class ForEachLoop {
    public static void main(String[] args)
    {
        int[] nums = new int[4];
        nums[0] = 4;
        nums[1] = 8;
        nums[2] = 3;
        nums[3] = 9;

        for(int i: nums) System.out.print(i + " ");
        System.out.println();
        System.out.println(Arrays.toString(nums));
    }
}
