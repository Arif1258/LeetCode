1class Solution {
2    public boolean canMakeSubsequence(String s, String t) {
3        int n = s.length();
4        int m = t.length();
5        int i = 0, j = 0;
6
7        if (n > m) return false;
8        if (n == 0) return true;
9
10        for (int k = 0; k < m; k++) {
11            char ch = t.charAt(k);
12
13            if (j < n && s.charAt(j) == ch) {
14                j++;
15            }
16
17            j = Math.max(j, i + 1);
18
19            if (i < n && s.charAt(i) == ch) {
20                i++;
21            }
22
23            if (j >= n) return true;
24        }
25
26        return false;
27    }
28}