// LeetCode provides the TreeNode class.
class Solution {
    TreeNode newRoot = null;
    TreeNode current = null;

    public TreeNode increasingBST(TreeNode root) {
        inorder(root);
        return newRoot;
    }

    private void inorder(TreeNode node) {
        if (node == null) return;
        inorder(node.left);
        if (newRoot == null) {
            newRoot = new TreeNode(node.val);
            current = newRoot;
        } else {
            current.right = new TreeNode(node.val);
            current = current.right;
        }
        inorder(node.right);
    }
}
