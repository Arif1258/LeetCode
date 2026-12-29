1class Solution {
2    public int maxProfit(int n, int[][] edges, int[] score) {
3        int[] pre = new int[n];
4
5        for (int[] edge : edges) {
6            pre[edge[1]] |= (1 << edge[0]);
7        }
8
9        int size = 1 << n;
10        int[] dp = new int[size];
11
12        Arrays.fill(dp, -1);
13        dp[0] = 0;
14
15        for (int mask = 0; mask < size; mask++) {
16            if (dp[mask] == -1) continue;
17
18            int pos = Integer.bitCount(mask) + 1;
19
20            for (int i = 0; i < n; i++) {
21                if ((mask & (1 << i)) == 0 &&
22                    (mask & pre[i]) == pre[i]) {
23
24                    int nextMask = mask | (1 << i);
25
26                    dp[nextMask] = Math.max(
27                        dp[nextMask],
28                        dp[mask] + score[i] * pos
29                    );
30                }
31            }
32        }
33
34        return dp[size - 1];
35    }
36}