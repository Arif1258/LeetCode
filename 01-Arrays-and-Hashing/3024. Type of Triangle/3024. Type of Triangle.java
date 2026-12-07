1class Solution {
2    public String triangleType(int[] nums) {
3        int a = nums[0];
4        int b = nums[1];
5        int c = nums[2];
6
7        if (a + b <= c || b + c <= a || a + c <= b)
8            return none;
9
10        if (a == b && b == c)
11            return equilateral;
12
13        if (a == b || b == c || a == c)
14            return isosceles;
15
16        return scalene;
17    }
18}