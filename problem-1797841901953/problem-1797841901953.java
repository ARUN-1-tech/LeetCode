// Last updated: 12/21/2026, 2:01:41 PM
1class Solution {
2    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
3        int n=grid.length,m=grid[0].length;
4        while(k>0){
5            int t=grid[n-1][m-1];
6            for(int i=n-1;i>=0;i--){
7                for(int j=m-1;j>=0;j--){
8                    if(i==0 && j==0) grid[0][0]=t;
9                    else if(j==0) grid[i][j]=grid[i-1][m-1];
10                    else grid[i][j]=grid[i][j-1];
11                }
12            }
13            k--;
14        }
15        List<List<Integer>> result = new ArrayList<>();
16        for (int[] row : grid) {
17            List<Integer> list = new ArrayList<>(row.length);
18            for (int val : row) {
19                list.add(val);
20            }
21            result.add(list);
22        }
23        return result;
24    }
25}