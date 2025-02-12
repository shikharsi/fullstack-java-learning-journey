package Tree;

class Node{
    int data;
    Node left;
    Node right;

    public Node(int data){
        this.data=data;
    }
}

public class BinaryTree {

    Node root;
    public void insert(int n) {
        root=inserRec(n, root);
    }

    public Node inserRec(int n, Node root){
        if(root==null){
            root=new Node(n);
        }else if(root.data<n){
            root.right=inserRec(n, root.right);
        }else if(root.data>n){
            root.left=inserRec(n, root.left);
        }
        return root;
    }

    public void inOrder() {
        inOrderRec(root);
    }
        
    public void inOrderRec(Node root) {
        if(root!=null){
            inOrderRec(root.left);
            System.out.print(root.data +"  ");
            inOrderRec(root.right);
        }
    }      

}
