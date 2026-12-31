1class Solution {
2    public int findCenter(int[][] edges) {
3        int a = edges[0][0];
4        int b = edges[0][1];
5
6        if (a == edges[1][0] || a == edges[1][1]) {
7            return a;
8        }
9
10        return b;
11    }
12}