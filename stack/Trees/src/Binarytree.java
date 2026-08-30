import java.util.Scanner;

class Binarytree {

    public Binarytree() {

    }

    private static class Node {
        int value;
        Node left;
        Node right;

        public Node(int value) {
            this.value = value;
        }
    }

    private Node root;

    public void populate(Scanner sc) {
        System.out.println("Entre the root Node");
        int value = sc.nextInt();
        root = new Node(value);
        populate(sc, root);
    }

    public void populate(Scanner sc, Node node) {
        System.out.println("do you want to enter left of it->" + node.value);
        int leftchoise = sc.nextInt();
        if (leftchoise==1) {
            System.out.println("enter the value to the left of" + node.value);
            int value = sc.nextInt();
            node.left = new Node(value);
            populate(sc, node.left);
        }
        System.out.println("do you want to enter right of it->" + node.value);
        int rightchoise = sc.nextInt();
        if (rightchoise==1) {
            System.out.println("enter the value to the right of" + node.value);
            int value = sc.nextInt();
            node.right = new Node(value);
            populate(sc, node.right);
        }

    }
        public void display() {
            display(root, "Roots: ");
        }
        private void display(Node node,String details) {
                if (node == null) {
                    return;
                }
                System.out.println(details+node.value);
                display(node.left,"Left of "+node.value+": ");
                display(node.right,"Right of "+ node.value+": ");
            }
        public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Binarytree tree= new Binarytree();
        tree.populate(sc);
            System.out.println("\nTreeStructure");
        tree.display();
        }
    }
