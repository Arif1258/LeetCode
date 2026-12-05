1class Solution {
2    public String resultingString(String s) {
3        StringBuilder sb = new StringBuilder();
4
5        for (char ch : s.toCharArray()) {
6            int n = sb.length();
7
8            if (n > 0) {
9                char prev = sb.charAt(n - 1);
10                int diff = Math.abs(prev - ch);
11
12                if (diff == 1 || diff == 25) {
13                    sb.deleteCharAt(n - 1);
14                    continue;
15                }
16            }
17
18            sb.append(ch);
19        }
20
21        return sb.toString();
22    }
23}