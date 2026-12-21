1class Solution {
2    private Boolean[][][] dp;
3
4    public boolean possiblyEquals(String s1, String s2) {
5        int n = s1.length();
6        int m = s2.length();
7
8        dp = new Boolean[n + 1][m + 1][2001];
9
10        return dfs(0, 0, 0, s1, s2);
11    }
12
13    private boolean dfs(int i, int j, int diff,
14                        String s1, String s2) {
15
16        int n = s1.length();
17        int m = s2.length();
18
19        if (i == n && j == m) {
20            return diff == 0;
21        }
22
23        if (dp[i][j][diff + 1000] != null) {
24            return dp[i][j][diff + 1000];
25        }
26
27        // Process digits from s1
28        if (diff <= 0) {
29            int num = 0;
30
31            for (int k = i; k < n &&
32                    Character.isDigit(s1.charAt(k)); k++) {
33
34                num = num * 10 + (s1.charAt(k) - '0');
35
36                if (dfs(k + 1, j, diff + num, s1, s2)) {
37                    return dp[i][j][diff + 1000] = true;
38                }
39            }
40        }
41
42        // Process digits from s2
43        if (diff >= 0) {
44            int num = 0;
45
46            for (int k = j; k < m &&
47                    Character.isDigit(s2.charAt(k)); k++) {
48
49                num = num * 10 + (s2.charAt(k) - '0');
50
51                if (dfs(i, k + 1, diff - num, s1, s2)) {
52                    return dp[i][j][diff + 1000] = true;
53                }
54            }
55        }
56
57        // Match a letter from s1 with a wildcard from s2
58        if (diff < 0 && i < n &&
59                Character.isLetter(s1.charAt(i))) {
60
61            if (dfs(i + 1, j, diff + 1, s1, s2)) {
62                return dp[i][j][diff + 1000] = true;
63            }
64        }
65
66        // Match a letter from s2 with a wildcard from s1
67        if (diff > 0 && j < m &&
68                Character.isLetter(s2.charAt(j))) {
69
70            if (dfs(i, j + 1, diff - 1, s1, s2)) {
71                return dp[i][j][diff + 1000] = true;
72            }
73        }
74
75        // Match two actual letters
76        if (diff == 0 && i < n && j < m &&
77                Character.isLetter(s1.charAt(i)) &&
78                s1.charAt(i) == s2.charAt(j)) {
79
80            if (dfs(i + 1, j + 1, 0, s1, s2)) {
81                return dp[i][j][diff + 1000] = true;
82            }
83        }
84
85        return dp[i][j][diff + 1000] = false;
86    }
87}