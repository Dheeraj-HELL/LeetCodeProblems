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
    public List<Double> averageOfLevels(TreeNode root) {
        Queue<TreeNode> queue= new LinkedList<TreeNode>();
        List<Double> wrapList= new ArrayList<Double>();
        
        if(root==null) return wrapList;
        queue.offer(root);
        while(!queue.isEmpty()){
            int level=queue.size();
            Double averageLevel=0.00000;
            for(int i=0; i<level; i++){
                TreeNode currNode=queue.poll();
                if(currNode.left!=null) queue.offer(currNode.left);
                if(currNode.right!=null) queue.offer(currNode.right);
                averageLevel+=currNode.val;
            }
            averageLevel/=level;
            wrapList.add(averageLevel);
        }
        return wrapList;
    }
}