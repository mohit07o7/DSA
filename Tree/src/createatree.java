import java.util.*;

class createatree {

    static class TreeNode {
       int val;
       TreeNode left;
       TreeNode right;
       TreeNode(int val){
           this.val=val;
       }
    }


    static Scanner sc = new Scanner(System.in);

    static TreeNode buildTree() {
        System.out.println("Enter node value(-1 for no node)");
        int value= sc.nextInt();
        if(value==-1){
            return  null;
        }
        TreeNode root= new TreeNode(value);
        System.out.println("Entre left child of" + value);
        root.left=buildTree();
        System.out.println("Entre right child of" + value);
        root.right=buildTree();
        return root;
    }

    // Just to check whether the tree was constructed correctly
    static void inorder(TreeNode root) {

        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        TreeNode root = buildTree();

        System.out.println("Inorder traversal:");
        inorder(root);
    }
}