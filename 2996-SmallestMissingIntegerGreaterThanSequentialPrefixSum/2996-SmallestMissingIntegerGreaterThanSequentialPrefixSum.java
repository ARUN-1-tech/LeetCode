// Last updated: 12/8/2026, 11:36:30 AM
1class Solution {
2    public int missingInteger(int[] nums) {
3        int max = 0, en = 0;
4        for (int i = 1; i < nums.length; i++) {
5            if (nums[i] == nums[i - 1] + 1) {
6                max += nums[i - 1];
7                en = i;
8            }else{
9                break;
10            }
11        }
12        max += nums[en];
13        Arrays.sort(nums);
14        for (int i = 0; i < nums.length; i++) {
15            if (max == nums[i]) max = max + 1;
16        }
17        return max;
18    }
19}