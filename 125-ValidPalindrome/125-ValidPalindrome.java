// Last updated: 12/10/2026, 9:24:27 AM
1class Solution {
2    public boolean isPalindrome(String s) {
3        int i=0,j=s.length()-1;
4        while(i<j){
5            if(!Character.isLetterOrDigit(s.charAt(i))){
6                i++;
7                continue;
8            }else if(!Character.isLetterOrDigit(s.charAt(j))){
9                j--;
10                continue;
11            }
12            else if(Character.toLowerCase(s.charAt(i))!=Character.toLowerCase(s.charAt(j))){
13                return false;
14            }else{
15                i++;
16                j--;
17            }
18        }
19        return true;
20    }
21}