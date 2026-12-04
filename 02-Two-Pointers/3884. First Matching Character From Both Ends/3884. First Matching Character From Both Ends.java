1class Solution {
2    public int firstMatchingIndex(String s) {
3        int n = s.length();
4        for(int i=0; i<s.length(); i++){
5            if(s.charAt(i) == s.charAt(n-i-1)) return i;
6
7        }
8        return -1;
9    }
10}