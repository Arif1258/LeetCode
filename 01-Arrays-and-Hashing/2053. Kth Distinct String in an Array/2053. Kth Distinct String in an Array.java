1class Solution {
2    public String kthDistinct(String[] arr, int k) {
3        HashMap<String, Integer> map = new HashMap<>();
4
5        for (String s : arr) {
6            map.put(s, map.getOrDefault(s, 0) + 1);
7        }
8
9        for (String s : arr) {
10            if (map.get(s) == 1) {
11                k--;
12
13                if (k == 0) {
14                    return s;
15                }
16            }
17        }
18
19        return ;
20    }
21}