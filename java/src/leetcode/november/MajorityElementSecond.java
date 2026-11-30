package leetcode.november;

import java.util.ArrayList;
import java.util.List;

public class MajorityElementSecond {

    static List<Integer> majorityElement(int[] nums) {

        int count = 0;
        int seen = 0;

        List<Integer> result = new ArrayList<>();

        for (int i : nums) {
            if (!result.contains(seen) && count > nums.length / 3) {
                result.add(seen);
            }
            if (count == 0) {
                seen = i;
                count++;
            } else if (i == seen) {
                count++;
            } else {
                count--;
            }
        }
        System.out.println(seen);
        return  result;
    }

    static void main(String[] args) {
        System.out.println(majorityElement(new int[]{3, 2, 3}));

    }
}
