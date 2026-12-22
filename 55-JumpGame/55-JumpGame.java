// Last updated: 12/22/2026, 1:51:00 PM
1class Solution {
2    public boolean canJump(int[] nums) {
3        int n=nums.length;
4        int m=0;
5        for(int i=0;i<n;i++){
6            if(i > m) return false;
7            m=Math.max(m,i+nums[i]);
8        }
9        return true;
10    }
11}