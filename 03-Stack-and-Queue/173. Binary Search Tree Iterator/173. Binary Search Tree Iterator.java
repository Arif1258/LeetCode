1/**
2 * Definition for a binary tree node.
3 * public class TreeNode {
4 *     int val;
5 *     TreeNode left;
6 *     TreeNode right;
7 *     TreeNode() {}
8 *     TreeNode(int val) { this.val = val; }
9 *     TreeNode(int val, TreeNode left, TreeNode right) {
10 *         this.val = val;
11 *         this.left = left;
12 *         this.right = right;
13 *     }
14 * }
15 */
16class BSTIterator {
17    Stack<TreeNode> s = new Stack<>();
18
19    public void storeleafnodes(TreeNode root) {
20        while (root != null) {
21            s.push(root);
22            root = root.left;
23        }
24    }
25
26    public BSTIterator(TreeNode root) {
27        storeleafnodes(root);
28    }
29
30    public int next() {
31        if (s.size() > 0) {
32            TreeNode ans = s.peek();
33
34            s.pop();
35            storeleafnodes(ans.right);
36            return ans.val;
37            
38        }
39        return -1;
40    }
41
42    public boolean hasNext() {
43        return s.size() > 0;
44    }
45}
46
47/**
48 * Your BSTIterator object will be instantiated and called as such:
49 * BSTIterator obj = new BSTIterator(root);
50 * int param_1 = obj.next();
51 * boolean param_2 = obj.hasNext();
52 */