// Last updated: 12/10/2026, 11:02:34 AM
1class Solution {
2    public int digitFrequencyScore(int n) {
3        Map<Integer,Integer> map=new HashMap<>();
4        int x=n;
5        while(x!=0){
6            int a=x%10;
7            x=x/10;
8            map.put(a,map.getOrDefault(a,0)+1);
9        }
10        int z=0;
11        for(Map.Entry<Integer,Integer>entry:map.entrySet()){
12            z+=entry.getKey()*entry.getValue();
13        }
14        return z;
15    }
16}