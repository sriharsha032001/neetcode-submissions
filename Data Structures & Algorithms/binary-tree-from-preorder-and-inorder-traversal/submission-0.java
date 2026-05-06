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
    public TreeNode buildTree(int[] preorder, int[] inorder) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < inorder.length ; i++){

            map.put(inorder[i],i);
        }

        TreeNode root = construct(preorder, 0 , preorder.length - 1,
                                inorder, 0 , inorder.length - 1, map);

        return root;
    }

        public TreeNode construct(int[] preOrder, int preStart, int preEnd,
                                    int[] inOrder, int inStart, int inEnd,
                                    Map<Integer,Integer> map)   {

            if(preStart > preEnd || inStart > inEnd) {
                return null;
            }

            TreeNode root = new TreeNode(preOrder[preStart]);

            int inRoot = map.getOrDefault(root.val, -1);
            int numsLeft = inRoot - inStart;

            root.left = construct(preOrder, preStart + 1, preStart + numsLeft + 1,
                                inOrder, inStart , inRoot - 1, map);
            root.right = construct(preOrder, preStart + numsLeft + 1, preEnd,
                                    inOrder, inRoot + 1, inEnd, map);

            return root; 
   }
}
