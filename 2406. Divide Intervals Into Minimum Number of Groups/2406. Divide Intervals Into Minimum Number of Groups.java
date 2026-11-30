1class Solution {
2    public int minGroups(int[][] intervals) {
3        int n = intervals.length;
4        int[] arr = new int[n];
5        int[] dep = new int[n];
6
7        for (int i = 0; i < n; i++) {
8            arr[i] = intervals[i][0];
9            dep[i] = intervals[i][1];
10        }
11
12        Arrays.sort(arr);
13        Arrays.sort(dep);
14
15        int i = 0, j = 0;
16        int cnt = 0, maxCnt = 0;
17
18        while (i < n) {
19            if (arr[i] <= dep[j]) {
20                cnt++;
21                i++;
22            } else {
23                cnt--;
24                j++;
25            }
26
27            maxCnt = Math.max(maxCnt, cnt);
28        }
29
30        return maxCnt;
31    }
32}