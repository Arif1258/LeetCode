1class Solution {
2    public TreeNode lowestCommonAncestor(TreeNode root,
3                                         TreeNode p,
4                                         TreeNode q) {
5        while (root != null) {
6            if (p.val < root.val && q.val < root.val) {
7                root = root.left;
8            }
9            else if (p.val > root.val && q.val > root.val) {
10                root = root.right;
11            }
12            else {
13                return root;
14            }
15        }
16
17        return null;
18    }
19}