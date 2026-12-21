// Last updated: 12/21/2026, 9:32:05 AM
1class Solution {
2    public int[][] matrixReshape(int[][] mat, int r, int c) {
3        int n = mat.length, m = mat[0].length, x = 0, y = 0;
4        if ((n * m) != (r * c)) return mat;
5        
6        int[][] arr = new int[r][c];
7        for (int i = 0; i < n; i++) {
8            for (int j = 0; j < m; j++) {
9                if (y == c) {
10                    x++;
11                    y = 0;
12                }
13                arr[x][y] = mat[i][j];
14                y++;
15            }
16        }
17        return arr;
18    }
19}
20