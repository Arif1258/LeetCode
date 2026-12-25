1class Solution {
2    public boolean findTarget(TreeNode root, int k) {
3        if (root == null) return false;
4
5        BSTIterator l = new BSTIterator(root, false);
6        BSTIterator r = new BSTIterator(root, true);
7
8        int i = l.next();
9        int j = r.next();
10
11        while (i < j) {
12            if (i + j == k) return true;
13            else if (i + j < k) i = l.next();
14            else j = r.next();
15        }
16
17        return false;
18    }
19
20    class BSTIterator {
21        private Stack<TreeNode> stack = new Stack<>();
22        private boolean reverse;
23
24        public BSTIterator(TreeNode root, boolean reverse) {
25            this.reverse = reverse;
26            pushAll(root);
27        }
28
29        public int next() {
30            TreeNode node = stack.pop();
31
32            if (reverse == false) {
33                pushAll(node.right);
34            } else {
35                pushAll(node.left);
36            }
37
38            return node.val;
39        }
40
41        private void pushAll(TreeNode node) {
42            while (node != null) {
43                stack.push(node);
44
45                if (reverse == false) {
46                    node = node.left;
47                } else {
48                    node = node.right;
49                }
50            }
51        }
52    }
53}