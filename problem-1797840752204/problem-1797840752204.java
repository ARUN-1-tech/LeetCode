// Last updated: 12/21/2026, 1:42:32 PM
1class Solution {
2    public int[][] transpose(int[][] matrix) {
3        int m = matrix.length;
4        int n = matrix[0].length;
5
6        int[][] result = new int[n][m];
7        for(int i=0; i<m; i++){
8            for(int j=0; j<n; j++){
9                result[j][i] = matrix[i][j];  
10            }
11        }
12        return result;
13    }
14}