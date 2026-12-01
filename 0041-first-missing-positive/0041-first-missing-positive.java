import java.util.*;

class Solution {
    public int firstMissingPositive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        // Store all positive numbers in HashSet
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] > 0) {
                set.add(nums[i]);
            }
        }

        // Check numbers starting from 1
        for(int i = 1; i <= nums.length + 1; i++) {

            if(!set.contains(i)) {
                return i;
            }
        }

        return nums.length + 1;
    }
}