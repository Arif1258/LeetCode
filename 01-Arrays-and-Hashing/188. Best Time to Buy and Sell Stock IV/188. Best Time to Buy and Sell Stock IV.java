1class Solution {
2    public int maxProfit(int k, int[] prices) {
3        int[] buy = new int[k + 1];
4        int[] sell = new int[k + 1];
5
6        Arrays.fill(buy, Integer.MIN_VALUE);
7
8        for (int price : prices) {
9            for (int j = 1; j <= k; j++) {
10                buy[j] = Math.max(buy[j], sell[j-1] - price);
11
12                sell[j] = Math.max(sell[j], buy[j] + price);
13            }
14        }
15
16        return sell[k];
17    }
18}