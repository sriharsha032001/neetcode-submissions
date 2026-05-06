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
    int maxHeight = 0;
    public int diameterOfBinaryTree(TreeNode root) {

        int leftD = 0;
        int rightD = 0;
        

        if(root == null){
            return 0;
        }
        leftD = getHeight(root.left);
        rightD = getHeight(root.right);

        maxHeight = Math.max(maxHeight, leftD + rightD);

        diameterOfBinaryTree(root.left);
        diameterOfBinaryTree(root.right);
        
        return maxHeight;
    }

    public int getHeight(TreeNode root) { 

        if(root == null){
            return 0;
        }

        int leftHeight = 0;
        int rightHeight = 0;

        leftHeight = getHeight(root.left);
        rightHeight = getHeight(root.right);

        return 1 + Math.max(leftHeight, rightHeight);

    }
}
