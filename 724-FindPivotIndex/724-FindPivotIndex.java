// Last updated: 12/12/2026, 12:12:01 PM
1class Solution {
2    public int pivotIndex(int[] arr) {
3        int n=arr.length;
4        for(int i=0;i<n;i++){
5            int a=0,b=0;
6            for(int j=0;j<i;j++) a+=arr[j];
7            for(int j=i+1;j<n;j++) b+=arr[j];
8            if(a==b){
9                return i;
10            }
11        }
12        return -1;
13    }
14}