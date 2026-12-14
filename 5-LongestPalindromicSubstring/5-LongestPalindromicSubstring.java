// Last updated: 12/14/2026, 11:57:57 AM
1public class Solution {
2    public String longestPalindrome(String s) {
3        if (s.length() <= 1) {
4            return s;
5        }
6        int maxLen = 1;
7        int start = 0;
8        int end = 0;
9        boolean[][] dp = new boolean[s.length()][s.length()];
10        for (int i = 0; i < s.length(); ++i) {
11            dp[i][i] = true;
12            for (int j = 0; j < i; ++j) {
13                if (s.charAt(j) == s.charAt(i) && (i - j <= 2 || dp[j + 1][i - 1])) {
14                    dp[j][i] = true;
15                    if (i - j + 1 > maxLen) {
16                        maxLen = i - j + 1;
17                        start = j;
18                        end = i;
19                    }
20                }
21            }
22        }
23        return s.substring(start, end + 1);
24    }
25}