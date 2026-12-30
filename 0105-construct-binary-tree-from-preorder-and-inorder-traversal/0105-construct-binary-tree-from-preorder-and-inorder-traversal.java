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
    public TreeNode helper(int[]preorder , int[]inorder ,int  prelow ,int  prehigh , int inlow , int inhigh){
        if(prelow > prehigh || inlow > inhigh)return null;
        TreeNode root = new TreeNode(preorder[prelow]);
        int r = 0;
        while(inorder[r] !=preorder[prelow])r++;
        int leftSize = r-inlow;
        root.left = helper(preorder , inorder,prelow+1 , prelow+leftSize ,inlow , r-1 );
        root.right = helper(preorder , inorder  , prelow+leftSize+1,prehigh , r+1 , inhigh);
        return root ;






    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = preorder.length;
        return helper(preorder , inorder , 0 , n-1,0 , n-1);
        
        
    }
}