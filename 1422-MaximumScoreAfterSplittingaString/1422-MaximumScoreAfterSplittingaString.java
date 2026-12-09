// Last updated: 12/9/2026, 11:23:24 AM
1class Solution {
2    public int maxScore(String s) {
3        int r=0,l=0,ans=0;
4        for(int i=0;i<s.length();i++){
5            if(s.charAt(i)=='1') r++;
6            System.out.println(r);
7        }
8        for(int i=0;i<s.length()-1;i++){
9            if(s.charAt(i)=='1') r--;
10            else l++;
11            ans=Math.max(l+r,ans);
12        }
13        return ans;
14    }
15}