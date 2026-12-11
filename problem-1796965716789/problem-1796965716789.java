// Last updated: 12/11/2026, 10:38:36 AM
1class Solution {
2    public boolean areSimilar(int[][] mat, int k) {
3        int n=mat.length;
4        int m=mat[0].length;
5        int[][] arr=new int[n][m];
6        k=k%m;
7        for(int i=0;i<n;i++){
8            for(int j=0;j<m;j++){
9                arr[i][j]=mat[i][j];
10            }
11        }
12        for(int i=0;i<n;i++){
13            int a=k;
14            while(a>0){
15                int temp=mat[i][0];
16                for(int j=0;j<m-1;j++){
17                    mat[i][j]=mat[i][j+1];
18                    System.out.print(mat[i][j]+" ");
19                }
20                mat[i][m-1]=temp;
21                System.out.println(mat[i][m-1]);
22                a--;
23            }
24        }
25        for(int i=0;i<n;i++){
26            for(int j=0;j<m;j++){
27                if(arr[i][j]!=mat[i][j]) return false;
28            }
29        }
30        return true;
31    }
32}