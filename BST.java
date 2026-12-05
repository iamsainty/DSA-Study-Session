public class BST {

    public static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
        }
    }

    public static Node getInorderSuccessor(Node node){

        node = node.right;
        
        while(node.left != null){
            node = node.left;
        }
        return node;
    }
    

    public static Node delete(Node node, int val){

        if(node.data > val){
            node.left = delete(node.left, val);
        }
        else if(node.data < val){
            node.right = delete(node.right, val);
        }
        else{

            if(node.left == null) return node.right;
            if(node.right == null) return node.left;

            Node IS = getInorderSuccessor(node);

            node.data = IS.data;

            node.right = delete(node.right, IS.data);
        }

        return node;
    }

    public static void inOrder(Node root) {
        if (root == null) {
            return;
        }
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public static void main(String[] args) {
        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(15);
        root.left.left = new Node(2);
        root.left.right = new Node(7);
        root.right.left = new Node(12);
        root.right.right = new Node(17);

        inOrder(root);
    }
}
