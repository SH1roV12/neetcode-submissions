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
		List<List<Integer>> all  = new ArrayList<>();
		if (root == null){
			return all;
		}
		Deque<TreeNode>  someQueue  =  new ArrayDeque<>();
		someQueue.add(root);
		while(someQueue.size() > 0){
			List<Integer>  curFloor = new ArrayList<>();
			for (int i = someQueue.size() ; i > 0; i-- ){
				TreeNode  cur =  someQueue.poll();
				if (cur.left  !=  null)
				someQueue.add(cur.left);
				if  (cur.right !=  null)
				someQueue.add(cur.right);
				curFloor.add(cur.val);
			}
			all.add(curFloor);
		}
		return all;
	}
}
