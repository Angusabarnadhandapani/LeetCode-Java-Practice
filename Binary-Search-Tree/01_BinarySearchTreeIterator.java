import java.util.Stack;

// LeetCode provides the TreeNode class.
class BSTIterator {
    private Stack<TreeNode> stack = new Stack<>();

    public BSTIterator(TreeNode root) {
        pushLeft(root);
    }

    private void pushLeft(TreeNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }

    public int next() {
        TreeNode current = stack.pop();
        if (current.right != null) pushLeft(current.right);
        return current.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }
}
