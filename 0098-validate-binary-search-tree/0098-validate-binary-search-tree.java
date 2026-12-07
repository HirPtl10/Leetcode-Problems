/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    void checkLeft(TreeNode root, ArrayList<Integer> left) {
        if(root == null){
            return;
        }

        checkLeft(root.left, left);
        left.add(root.val);
        checkLeft(root.right, left);
    }

    void checkRight(TreeNode root, ArrayList<Integer> right) {
        if(root == null) {
            return;
        }

        checkRight(root.right, right);
        right.add(root.val);
        checkRight(root.left, right);
    }
    public boolean isValidBST(TreeNode root) { 
        ArrayList<Integer> left = new ArrayList<>();
        ArrayList<Integer> right = new ArrayList<>();
        checkLeft(root.left, left);
        checkRight(root.right, right);
        right.add(root.val);
        left.add(root.val);

        for(int i = 0; i < left.size() - 1; i++) {
            if(left.get(i) >= left.get(i+1)) {
                return false;
            }
        }

        for(int i = 0; i < right.size() - 1; i++) {
            if(right.get(i) <= right.get(i+1)) {
                return false;
            }
        }

        return true;
    }
}