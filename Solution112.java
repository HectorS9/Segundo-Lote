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
class Solution112 {
    public boolean hasPathSum(TreeNode root, int targetSum) {
    return buscar(root, targetSum, 0);
}  
    public boolean buscar (TreeNode root, int targetSum, int suma){

     if (root ==null){
        return false;
     }

     if (root.left ==null && root.right ==null){
        return suma+root.val==targetSum;
     }
     return buscar (root.left,targetSum, suma+root.val) || buscar (root.right, targetSum, suma+root.val);
    }
}