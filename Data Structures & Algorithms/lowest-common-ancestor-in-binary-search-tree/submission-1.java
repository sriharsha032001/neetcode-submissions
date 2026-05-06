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

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        
        TreeNode lowestCommonancestor = lca(root,p,q);

        return lowestCommonancestor;
    }

    public TreeNode lca(TreeNode root, TreeNode p, TreeNode q){

        if(root == null || p == null || q == null) {
            return null;
        }

        TreeNode lca = root;

        if(root.val >= p.val && root.val < q.val){
            lca = root;
        }
        if(root.val > p.val && root.val > q.val){
            return lca(root.left, p,q);
        }
         if(root.val < p.val && root.val < q.val){
            return lca(root.right, p,q);
        }

        return lca;
    }
}
