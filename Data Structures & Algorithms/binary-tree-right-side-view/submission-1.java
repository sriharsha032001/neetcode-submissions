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
    public List<Integer> rightSideView(TreeNode root) {

        List<Integer> list = new LinkedList<>();
        rightView(root, list, 0);

        return list;
    }
    public int rightView(TreeNode root , List<Integer> list, int level){

        if(root == null){
            return 0;
        }
        if(list.size() == level){
            list.add(root.val);
        }
        rightView(root.right,list,level + 1);
        rightView(root.left,list,level + 1);

        return level;
    }
}
