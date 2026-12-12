// Last updated: 12/12/2026, 12:09:20 PM
1class Solution {
2    public void rotate(int[] nums, int k) {
3        int n = nums.length;
4        k = k % n; 
5        
6        int i = 0, j = n - 1;
7        replace(nums, i, j);
8        replace(nums, i, k - 1);
9        replace(nums, k, j);
10    }
11    
12    public int[] replace(int[] nums, int l, int r){
13        while(l <= r){
14            int t = nums[l];
15            nums[l] = nums[r];
16            nums[r] = t;
17            l++; r--;
18        }
19        return nums;
20    }
21}
22