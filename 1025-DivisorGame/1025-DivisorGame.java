// Last updated: 12/11/2026, 10:09:58 AM
1class Solution {
2    public boolean divisorGame(int n) {
3        // for(int x=1;x<n;x++){
4        //     int i=n;
5        //     while(i>0){
6        //         if(i%x==0) {
7        //             i=i-x;
8        //         }else return false;
9        //     }
10        // }
11        // return true;
12        n=n-1;
13        if(n%2==1) return true;
14        else return false;
15
16    }
17}