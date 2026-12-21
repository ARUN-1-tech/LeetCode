// Last updated: 12/21/2026, 9:01:52 AM
1class Solution {
2    public int maxArea(int[] nums) {
3        int i=0,j=nums.length-1,max=0;
4        while(i<j){
5            int x=nums[i]>nums[j]?nums[j]:nums[i];
6            max=Math.max(max,(j-i)*x);
7            if(nums[i]<nums[j]) i++;
8            else j--;
9        }
10        return max;
11    }
12}