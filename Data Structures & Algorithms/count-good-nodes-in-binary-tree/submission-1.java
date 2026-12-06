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
    int cnt = 0;
    public int goodNodes(TreeNode root) {
        if(root == null) return cnt;
        int maxsofar = root.val;
        count(root , maxsofar);
        return cnt;
    }
    public void count(TreeNode root , int maxsofar){
        if(root == null) return;
        if(root.val >= maxsofar){
            cnt++;
            maxsofar = root.val;
        }
        count(root.left , maxsofar);
        count(root.right , maxsofar);
    }
}
