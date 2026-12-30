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
    int dia;
    public int level(TreeNode root){
        if(root == null ) return 0;
        int levelL = level(root.left);
        int rightL = level(root.right);
        int max = levelL + rightL;
        dia = Math.max(dia , max);
        return 1+Math.max(levelL,rightL);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        dia  = 0;
        level(root);
        return dia;
        
        
    }
}