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
        List<Integer> answ = new ArrayList<>();
        if(root==null){
            return answ;
        }
        Deque<TreeNode> someQueue = new ArrayDeque<>();
        someQueue.add(root);
        while (!someQueue.isEmpty()){
            answ.add(someQueue.peekLast().val);
            int size = someQueue.size() ;
            for (int i = 0; i < size; i++){
                TreeNode curNode = someQueue.pollFirst();
                if (curNode.left != null){
                    someQueue.addLast(curNode.left);
                }
                if (curNode.right != null){
                    someQueue.addLast(curNode.right);
                }
            }
        }
        return answ;
    }
}
