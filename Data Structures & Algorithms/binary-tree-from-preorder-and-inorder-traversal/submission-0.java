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
    int pre_index = 0;
    int in_index = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return dfs(preorder, inorder, 1001);
    }

    private TreeNode dfs(int[] preorder, int[] inorder, int limit) {
        if (pre_index >= preorder.length) {
            return null;
        }
        if (inorder[in_index] == limit) {
            in_index++;
            return null;
        }
        TreeNode node = new TreeNode(preorder[pre_index++]);
        node.left = dfs(preorder, inorder, node.val);
        node.right = dfs(preorder, inorder, limit);
        return node;        
    }
}
