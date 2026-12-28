1class Solution {
2    public int minLights(int[] lights) {
3        int n = lights.length;
4        int[] diff = new int[n + 1];
5
6        for (int i = 0; i < n; i++) {
7            if (lights[i] > 0) {
8                int l = Math.max(0, i - lights[i]);
9                int r = Math.min(n - 1, i + lights[i]);
10
11                diff[l]++;
12                diff[r + 1]--;
13            }
14        }
15
16        int count = 0, active = 0;
17        int covered = -1;
18
19        for (int i = 0; i < n; i++) {
20            active += diff[i];
21
22            if (active == 0 && i > covered) {
23                count++;
24                covered = i + 2;
25            }
26        }
27
28        return count;
29    }
30}