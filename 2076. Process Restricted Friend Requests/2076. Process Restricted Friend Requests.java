1class Solution {
2    int[] parent;
3    int[] size;
4
5    private int find(int node) {
6        if (parent[node] == node)
7            return node;
8
9        return parent[node] = find(parent[node]);
10    }
11
12    private void union(int u, int v) {
13        if (size[u] < size[v]) {
14            parent[u] = v;
15            size[v] += size[u];
16        } else {
17            parent[v] = u;
18            size[u] += size[v];
19        }
20    }
21
22    public boolean[] friendRequests(int n, int[][] restrictions,
23                                    int[][] requests) {
24        parent = new int[n];
25        size = new int[n];
26
27        for (int i = 0; i < n; i++) {
28            parent[i] = i;
29            size[i] = 1;
30        }
31
32        boolean[] ans = new boolean[requests.length];
33
34        for (int i = 0; i < requests.length; i++) {
35            int u = find(requests[i][0]);
36            int v = find(requests[i][1]);
37
38            if (u == v) {
39                ans[i] = true;
40                continue;
41            }
42
43            boolean valid = true;
44
45            for (int[] restriction : restrictions) {
46                int x = find(restriction[0]);
47                int y = find(restriction[1]);
48
49                if ((x == u && y == v) ||
50                    (x == v && y == u)) {
51                    valid = false;
52                    break;
53                }
54            }
55
56            if (valid) {
57                union(u, v);
58                ans[i] = true;
59            }
60        }
61
62        return ans;
63    }
64}