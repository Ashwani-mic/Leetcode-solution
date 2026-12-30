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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
       
        List<List<Integer>> ans = new ArrayList<>();
         if(root == null)return ans;
        boolean leftToright  = true;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            LinkedList<Integer> level = new LinkedList<>();
            int size = q.size();
            for(int i = 0 ;i<size;i++){
                TreeNode n= q.remove();
                if(!leftToright){
                    level.addFirst(n.val);
                }
                else{
                    level.addLast(n.val);
                }
                if(n.left !=null){
                    q.add(n.left);
                }
                if(n.right !=null){
                    q.add(n.right);
                }

            }
            ans.add(level);
            leftToright = !leftToright;
        }
        return ans;
        
    }
}