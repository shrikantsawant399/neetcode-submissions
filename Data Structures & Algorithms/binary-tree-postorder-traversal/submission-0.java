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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if(root != null) traverseTree(root, result);
        return result;
    }

    public void traverseTree(TreeNode root, List<Integer> result){
        if(root.left != null) traverseTree(root.left, result);
        if(root.right != null) traverseTree(root.right, result);
        result.add(root.val);
    }
}