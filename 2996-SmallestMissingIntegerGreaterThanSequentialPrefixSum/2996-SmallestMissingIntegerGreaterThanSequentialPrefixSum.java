// Last updated: 12/8/2026, 11:39:31 AM
1class Solution {
2    public int missingInteger(int[] nums) {
3        int max = nums[0];
4        for (int i = 1; i < nums.length; i++) {
5            if (nums[i] == nums[i - 1] + 1) max += nums[i];
6            else break;
7        }
8        Arrays.sort(nums);
9        for (int i = 0; i < nums.length; i++) {
10            if (max == nums[i]) max = max + 1;
11        }
12        return max;
13    }
14}