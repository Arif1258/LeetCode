1class Solution {
2    int[] parent;
3
4    public int find(int x) {
5        if (parent[x] == x) return x;
6
7        return parent[x] = find(parent[x]);
8    }
9
10    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
11        int n = s.length();
12        parent = new int[n];
13
14        for (int i = 0; i < n; i++) {
15            parent[i] = i;
16        }
17
18        for (List<Integer> pair : pairs) {
19            int u = find(pair.get(0));
20            int v = find(pair.get(1));
21
22            parent[u] = v;
23        }
24
25        HashMap<Integer, PriorityQueue<Character>> map = new HashMap<>();
26
27        for (int i = 0; i < n; i++) {
28            int root = find(i);
29
30            map.putIfAbsent(root, new PriorityQueue<>());
31            map.get(root).offer(s.charAt(i));
32        }
33
34        StringBuilder ans = new StringBuilder();
35
36        for (int i = 0; i < n; i++) {
37            ans.append(map.get(find(i)).poll());
38        }
39
40        return ans.toString();
41    }
42}