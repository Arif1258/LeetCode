1class Solution {
2    public int[] sortItems(int n, int m, int[] group,
3                           List<List<Integer>> beforeItems) {
4
5        for (int i = 0; i < n; i++) {
6            if (group[i] == -1) {
7                group[i] = m++;
8            }
9        }
10
11        List<List<Integer>> itemGraph = new ArrayList<>();
12        List<List<Integer>> groupGraph = new ArrayList<>();
13
14        for (int i = 0; i < n; i++) {
15            itemGraph.add(new ArrayList<>());
16        }
17
18        for (int i = 0; i < m; i++) {
19            groupGraph.add(new ArrayList<>());
20        }
21
22        int[] itemIndegree = new int[n];
23        int[] groupIndegree = new int[m];
24
25        for (int i = 0; i < n; i++) {
26            for (int prev : beforeItems.get(i)) {
27
28                itemGraph.get(prev).add(i);
29                itemIndegree[i]++;
30
31                if (group[prev] != group[i]) {
32                    groupGraph.get(group[prev]).add(group[i]);
33                    groupIndegree[group[i]]++;
34                }
35            }
36        }
37
38        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree);
39        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);
40
41        if (itemOrder.size() != n || groupOrder.size() != m) {
42            return new int[0];
43        }
44
45        List<List<Integer>> groupedItems = new ArrayList<>();
46
47        for (int i = 0; i < m; i++) {
48            groupedItems.add(new ArrayList<>());
49        }
50
51        for (int item : itemOrder) {
52            groupedItems.get(group[item]).add(item);
53        }
54
55        int[] ans = new int[n];
56        int index = 0;
57
58        for (int g : groupOrder) {
59            for (int item : groupedItems.get(g)) {
60                ans[index++] = item;
61            }
62        }
63
64        return ans;
65    }
66
67    private List<Integer> topoSort(List<List<Integer>> adj,
68                                   int[] indegree) {
69
70        Queue<Integer> q = new LinkedList<>();
71        List<Integer> order = new ArrayList<>();
72
73        for (int i = 0; i < indegree.length; i++) {
74            if (indegree[i] == 0) {
75                q.offer(i);
76            }
77        }
78
79        while (!q.isEmpty()) {
80            int node = q.poll();
81            order.add(node);
82
83            for (int next : adj.get(node)) {
84                indegree[next]--;
85
86                if (indegree[next] == 0) {
87                    q.offer(next);
88                }
89            }
90        }
91
92        return order;
93    }
94}