import java.util.Scanner;
import java.util.Stack;

public class preorderIterative {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static Scanner sc = new Scanner(System.in);

    static TreeNode buildTree() {
        int val = sc.nextInt();

        if (val == -1) return null;

        TreeNode root = new TreeNode(val);

        root.left = buildTree();
        root.right = buildTree();

        return root;
    }

    static void preorder(TreeNode root) {

        if (root == null) {
            return;
        }

        // Root -> Left -> Right
        Stack<TreeNode> st = new Stack<>();
        st.push(root);

        while (!st.empty()) {

            TreeNode curr = st.pop();

            System.out.print(curr.val + " ");

            TreeNode right = curr.right;
            if (right != null) {
                st.push(right);
            }

            TreeNode left = curr.left;
            if (left != null) {
                st.push(left);
            }
        }
    }

    public static void main(String[] args) {

        TreeNode root = buildTree();

        preorder(root);
    }
}