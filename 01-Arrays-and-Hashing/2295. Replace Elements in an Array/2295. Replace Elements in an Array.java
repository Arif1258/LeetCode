1class Solution {
2    public int[] arrayChange(int[] nums, int[][] operations) {
3        HashMap<Integer, Integer> map = new HashMap<>();
4
5        for (int i = 0; i < nums.length; i++) {
6            map.put(nums[i], i);
7        }
8
9        for (int[] op : operations) {
10            int index = map.get(op[0]);
11
12            nums[index] = op[1];
13
14            map.remove(op[0]);
15            map.put(op[1], index);
16        }
17
18        return nums;
19    }
20}