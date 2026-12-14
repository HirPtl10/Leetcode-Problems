/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {

    void solve(Node root) {
        if(root == null) {
            return;
        }    

        ArrayList<Node> arr = new ArrayList<>();
        Queue<Node> q = new LinkedList<>();

        q.add(root);
        int n = 1;

        while(!q.isEmpty()) {
            for(int i = 0; i < n; i++) {
                Node node = q.remove();
                arr.add(node);
                if(node.left != null) q.add(node.left);
                if(node.right != null) q.add(node.right);
            }

            int j = 0;
            for(j = 0; j < arr.size() - 1; j++) {
                Node node = arr.get(j);
                Node nextNode = arr.get(j+1);
                node.next = nextNode;
            }
            arr.get(j).next = null;
            n = q.size();
            arr.clear();
        }
    }

    public Node connect(Node root) {
        solve(root);
        return root;
    }
}