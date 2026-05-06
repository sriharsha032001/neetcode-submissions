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
    public int kthSmallest(TreeNode root, int k) {

        List<Integer> list = new ArrayList<>();
        int element = 0;

        sort(root, list);

        Collections.sort(list);

        element = list.get(k - 1);
    
        return element;
    }

    public List<Integer> sort(TreeNode root, List<Integer> list) {

        if(root == null){
            return list;
        }

        list.add(root.val);
        sort(root.left,list);
        sort(root.right,list);

        return list;

    }

}
