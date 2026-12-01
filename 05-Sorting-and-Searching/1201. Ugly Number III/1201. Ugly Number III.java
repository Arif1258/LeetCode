1class Solution {
2    public int nthUglyNumber(int n, int a, int b, int c) {
3        long ab = lcm(a, b);
4        long bc = lcm(b, c);
5        long ac = lcm(a, c);
6        long abc = lcm(ab, c);
7
8        long low = 1, high = 2000000000;
9
10        while (low <= high) {
11            long mid = low + (high - low) / 2;
12
13            long cnt = mid / a + mid / b + mid / c
14                     - mid / ab - mid / bc - mid / ac
15                     + mid / abc;
16
17            if (cnt >= n) {
18                high = mid - 1;
19            } else {
20                low = mid + 1;
21            }
22        }
23
24        return (int) low;
25    }
26
27    private long gcd(long a, long b) {
28        while (b != 0) {
29            long temp = a % b;
30            a = b;
31            b = temp;
32        }
33        return a;
34    }
35
36    private long lcm(long a, long b) {
37        return (a / gcd(a, b)) * b;
38    }
39}