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
     public int goodNodes(TreeNode root) {
        int answ = checkNode(root, root.val);
        return answ;
    }

    public int checkNode(TreeNode node, int max){
        int count = 0;
        if (node == null){
            return 0;
        }
        if (node.val >= max){
            max = node.val;
            count+=1;
        }
        count += checkNode(node.left, max);
        count += checkNode(node.right, max);
        return count;
    }
}
