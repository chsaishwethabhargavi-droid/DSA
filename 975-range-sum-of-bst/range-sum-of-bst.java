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
    int sum =0;
    public void preorder(TreeNode root, int l, int h){
        if(root==null){
            return;
        }
        if(root.val>=l&&root.val<=h){
            sum=sum+root.val;
        }
        preorder(root.left,l,h);
        preorder(root.right,l,h);
    }
    public int rangeSumBST(TreeNode root, int low, int high) {
        preorder(root,low,high);
        return sum;
    }
}