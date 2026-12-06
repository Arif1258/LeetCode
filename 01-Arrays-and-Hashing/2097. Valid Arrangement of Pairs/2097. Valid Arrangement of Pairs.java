1class Solution {
2    public int[][] validArrangement(int[][] pairs) {
3        Map<Integer, Deque<Integer>> adj = new HashMap<>();
4        Map<Integer, Integer> degree = new HashMap<>();
5
6        for (int[] pair : pairs) {
7            int u = pair[0];
8            int v = pair[1];
9
10            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
11
12            degree.put(u, degree.getOrDefault(u, 0) + 1);
13            degree.put(v, degree.getOrDefault(v, 0) - 1);
14        }
15
16        int start = pairs[0][0];
17
18        for (int node : degree.keySet()) {
19            if (degree.get(node) == 1) {
20                start = node;
21                break;
22            }
23        }
24
25        Deque<Integer> stack = new ArrayDeque<>();
26        List<Integer> path = new ArrayList<>();
27
28        stack.push(start);
29
30        while (!stack.isEmpty()) {
31            int node = stack.peek();
32
33            if (adj.containsKey(node) && !adj.get(node).isEmpty()) {
34                stack.push(adj.get(node).pollLast());
35            } else {
36                path.add(stack.pop());
37            }
38        }
39
40        Collections.reverse(path);
41
42        int[][] ans = new int[pairs.length][2];
43
44        for (int i = 0; i < pairs.length; i++) {
45            ans[i][0] = path.get(i);
46            ans[i][1] = path.get(i + 1);
47        }
48
49        return ans;
50    }
51}