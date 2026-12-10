// Last updated: 12/10/2026, 2:51:27 PM
1class Solution {
2    public int numWaterBottles(int num, int exc) {
3        int ans=num;
4        while(num>=exc){
5            ans+=num/exc;
6            num=(num/exc)+(num%exc);
7        }
8        return ans;
9    }
10}