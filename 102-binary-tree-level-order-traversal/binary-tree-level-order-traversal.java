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
        Queue<TreeNode> queue= new LinkedList<TreeNode>();
        List<List<Integer>> wrapList= new ArrayList<List<Integer>>();
        
        if(root==null) return wrapList;
        queue.offer(root);
        while(!queue.isEmpty()){
            int level=queue.size();
            List<Integer> subList= new ArrayList<Integer>(level);
            for(int i=0; i<level; i++){
                TreeNode currNode=queue.poll();
                if(currNode.left!=null) queue.offer(currNode.left);
                if(currNode.right!=null) queue.offer(currNode.right);
                subList.add(currNode.val);
            }
            wrapList.add(subList);
        }
        return wrapList;
    }
}