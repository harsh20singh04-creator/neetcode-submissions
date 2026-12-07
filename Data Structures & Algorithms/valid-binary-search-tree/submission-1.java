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
    public boolean isValidBST(TreeNode root) {
        return check(Integer.MIN_VALUE , root , Integer.MAX_VALUE);
    }
    private boolean check(int min , TreeNode root , int max){
        if(root == null) return true;
        if(root.val >= max || root.val <= min) return false;
        return check(min , root.left , root.val) && check(root.val , root.right , max);
    }
}
