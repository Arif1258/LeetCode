1
2class Solution {
3    public int minimumAverageDifference(int[] nums) {
4        int n = nums.length;
5
6        long totalSum = 0;
7        for (int num : nums) {
8            totalSum += num;
9        }
10
11        long leftSum = 0;
12        long minDiff = Long.MAX_VALUE;
13        int ans = 0;
14
15        for (int i = 0; i < n; i++) {
16            leftSum += nums[i];
17
18            long rightSum = totalSum - leftSum;
19
20            long leftAvg = leftSum / (i + 1);
21
22            long rightAvg = (i == n - 1)
23                ? 0
24                : rightSum / (n - i - 1);
25
26            long diff = Math.abs(leftAvg - rightAvg);
27
28            if (diff < minDiff) {
29                minDiff = diff;
30                ans = i;
31            }
32        }
33
34        return ans;
35    }
36}
37