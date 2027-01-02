package CollectionAPIFramework;

import java.util.*;

public class SOrting {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>();
        nums.add(43);
        nums.add(31);
        nums.add(72);
        nums.add(29);
        nums.add(49);
        System.out.println(nums);
        Collections.sort(nums);
        System.out.println(nums);

        // can change the sort logic
        // ordering this nums list based on their last digit

        Comparator<Integer> com = (i, j) -> {
            if (i % 10 > j % 10) {
                return 1;
            }
            return -1;
        };
        System.out.println(nums);
        Collections.sort(nums, com);
        System.out.println(nums);

    }
}
