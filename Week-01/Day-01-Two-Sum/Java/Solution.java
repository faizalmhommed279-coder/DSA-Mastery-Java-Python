import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int current = nums[i];
            int missing = target - current;

            if (seen.containsKey(missing)) {
                return new int[]{seen.get(missing), i};
            }

            seen.put(current, i);
        }

        return null;
    }
}