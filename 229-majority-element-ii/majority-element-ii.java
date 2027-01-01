import java.util.*;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int n = nums.length;

        Arrays.sort(nums);
        int count = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] == nums[i - 1]) {
                count++;
            } else {
                if (count > n / 3) {
                    ans.add(nums[i - 1]);
                }
                count = 1;
            }
        }

        if (n > 0 && count > n / 3) {
            ans.add(nums[n - 1]);
        }

        return ans;
    }
}