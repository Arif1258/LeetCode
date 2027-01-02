1class Solution {
2    public int secondHighest(String s) {
3        int largest = -1;
4        int secondLargest = -1;
5
6        for (char ch : s.toCharArray()) {
7            if (ch >= '0' && ch <= '9') {
8                int digit = ch - '0';
9
10                if (digit > largest) {
11                    secondLargest = largest;
12                    largest = digit;
13                } 
14                else if (digit < largest && digit > secondLargest) {
15                    secondLargest = digit;
16                }
17            }
18        }
19
20        return secondLargest;
21    }
22}