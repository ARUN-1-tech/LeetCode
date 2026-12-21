// Last updated: 12/21/2026, 11:57:47 AM
1class Solution {
2    public int[][] flipAndInvertImage(int[][] img) {
3        int n=img.length,m=img[0].length;
4        int k=0;
5        while(k<n){
6            int i=0,j=m-1;
7            while(i<=j){
8                int t=img[k][i]==0?1:0;
9                img[k][i]=img[k][j]==0?1:0;
10                img[k][j]=t;
11                i++;j--;
12            }
13            k++;
14        }
15
16        return img;
17    }
18}