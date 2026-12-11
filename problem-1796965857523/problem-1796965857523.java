// Last updated: 12/11/2026, 10:40:57 AM
1class Solution {
2    public boolean areSimilar(int[][] mat, int k) {
3        int n=mat.length,m=mat[0].length;
4        int[][] arr=new int[n][m];
5        k=k%m;
6        for(int i=0;i<n;i++){
7            for(int j=0;j<m;j++){
8                arr[i][j]=mat[i][j];
9            }
10        }
11        for(int i=0;i<n;i++){
12            int a=k;
13            while(a-->0){
14                int temp=mat[i][0];
15                for(int j=0;j<m-1;j++) mat[i][j]=mat[i][j+1];
16                mat[i][m-1]=temp;
17            }
18        }
19        for(int i=0;i<n;i++){
20            for(int j=0;j<m;j++){
21                if(arr[i][j]!=mat[i][j]) return false;
22            }
23        }
24        return true;
25    }
26}