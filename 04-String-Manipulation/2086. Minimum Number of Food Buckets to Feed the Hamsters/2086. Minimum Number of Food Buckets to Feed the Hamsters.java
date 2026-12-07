1class Solution {
2    public int minimumBuckets(String hamsters) {
3        char[] arr = hamsters.toCharArray();
4        int n = arr.length;
5        int count = 0;
6
7        for (int i = 0; i < n; i++) {
8            if (arr[i] == 'H') {
9
10                // Already has a bucket on the left
11                if (i > 0 && arr[i - 1] == 'B') {
12                    continue;
13                }
14
15                // Prefer placing a bucket on the right
16                if (i + 1 < n && arr[i + 1] == '.') {
17                    arr[i + 1] = 'B';
18                    count++;
19                }
20
21                // Otherwise, place a bucket on the left
22                else if (i > 0 && arr[i - 1] == '.') {
23                    arr[i - 1] = 'B';
24                    count++;
25                }
26
27                // No available position
28                else {
29                    return -1;
30                }
31            }
32        }
33
34        return count;
35    }
36}