// Last updated: 12/10/2026, 11:50:02 AM
1
2class Solution {
3    public int numberOfChild(int n, int k) {
4        int i = 0;
5        while (k > 0) {
6            while (k > 0 && i < n - 1) {
7                i++;
8                k--;
9            }
10            if (k == 0) {
11                return i;
12            }
13            while (k > 0 && i > 0) {
14                i--;
15                k--;
16            }
17            if (k == 0) {
18                return i;
19            }
20        }
21        return 0;
22    }
23}