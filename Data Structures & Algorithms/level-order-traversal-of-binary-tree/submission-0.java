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
    public List<List<Integer>> levelOrder(TreeNode root) {
        
        List<List<Integer>> list = new LinkedList<>();

        level(root,list,0);

        return list;
        
    }

    public void level(TreeNode root, List<List<Integer>> list, int level) {

        List<Integer> sublist = new LinkedList<>();

            if(root == null){
                return;
            }

            sublist.add(root.val);

            if(level == list.size()){
                list.add(sublist);
            }
            else {
                list.get(level).add(root.val);
            }
            
            level(root.left, list, level + 1);
            level(root.right, list, level + 1);

    }
}
