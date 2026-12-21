// Last updated: 12/21/2026, 9:30:52 AM
1class Solution {
2    public int[][] matrixReshape(int[][] mat, int r, int c) {
3        int[][] arr=new int[r][c];
4        int n=mat.length,m=mat[0].length,x=0,y=0;
5        if((n*m)!=(r*c)) return mat;
6        for(int i=0;i<n;i++){
7            for(int j=0;j<m;j++){
8                if(y==c){
9                    x++;
10                    y=0;
11                }
12                    arr[x][y]=mat[i][j];
13                    y++;
14                
15            }
16        }
17        return arr;
18    }
19}