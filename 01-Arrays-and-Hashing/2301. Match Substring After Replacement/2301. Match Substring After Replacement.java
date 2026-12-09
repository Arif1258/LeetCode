1class Solution {
2    public boolean matchReplacement(String s, String sub,
3                                    char[][] mappings) {
4        boolean[][] allowed = new boolean[128][128];
5
6        for (char[] mapping : mappings) {
7            allowed[mapping[0]][mapping[1]] = true;
8        }
9
10        int n = s.length();
11        int m = sub.length();
12
13        for (int i = 0; i <= n - m; i++) {
14            int j = 0;
15
16            while (j < m) {
17                char a = sub.charAt(j);
18                char b = s.charAt(i + j);
19
20                if (a != b && !allowed[a][b]) {
21                    break;
22                }
23
24                j++;
25            }
26
27            if (j == m) {
28                return true;
29            }
30        }
31
32        return false;
33    }
34}