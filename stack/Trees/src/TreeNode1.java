import java.util.*;

// Definition for a binary tree node
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    public int maxDepth(TreeNode root) {
        Stack<TreeNode> st = new Stack<>();
        int countl = 0;
        int countr = 0;

        if (root == null) {
            return 0;
        }

        if (root.left != null) {
            st.push(root.left);
            countl++;
        }
        if (root.right != null) {
            st.push(root.right);
            countr++;
        }

        return Math.max(countl, countr);
    }
}

public class TreeNode1 {
    public static void main(String[] args) {
        // Build a simple tree
        //        1
        //       / \
        //      2   3
        //         /
        //        4
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(4);

        Solution sol = new Solution();
        int depth = sol.maxDepth(root);

        System.out.println("Result of maxDepth: " + depth);
    }
}
