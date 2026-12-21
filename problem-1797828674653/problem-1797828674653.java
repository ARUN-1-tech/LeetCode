// Last updated: 12/21/2026, 10:21:14 AM
1class Solution {
2    public boolean isToeplitzMatrix(int[][] mat) {
3        int n=mat.length,m=mat[0].length;
4        for(int i=0;i<n;i++){
5            for(int j=0;j<m;j++){
6                int x=i,y=j;
7                while(x+1<n && y+1<m){
8                    if(mat[x][y]!=mat[x+1][y+1]) return false;
9                    x+=1;
10                    y+=1;
11                }
12            }
13        }
14        return true;
15    }
16}