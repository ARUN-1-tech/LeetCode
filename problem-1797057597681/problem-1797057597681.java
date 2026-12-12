// Last updated: 12/12/2026, 12:09:57 PM
1class Solution {
2    public void rotate(int[] arr, int k) {
3        int n=arr.length;
4        if(k>n) k=k%n;
5        reverse(arr,0,n-1);
6        reverse(arr,0,k-1);
7        reverse(arr,k,n-1);
8    }
9    public static int[] reverse(int[] arr,int st,int en){
10        while(st<=en){
11            int temp=arr[st];
12            arr[st]=arr[en];
13            arr[en]=temp;
14            st++;
15            en--;
16        }
17        return arr;
18    }
19}