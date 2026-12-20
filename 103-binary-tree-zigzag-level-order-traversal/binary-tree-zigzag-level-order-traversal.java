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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<List<Integer>>();
        if(root==null) return result;
        Deque<TreeNode> queue = new LinkedList<TreeNode>();

        boolean reverse = false;

        queue.offer(root);

        while(!queue.isEmpty()){
            LinkedList<Integer> currentLevel = new LinkedList<Integer>();
            int levelSize = queue.size();
            for(int i=0; i<levelSize; i++){
                if(!reverse){
                    TreeNode currNode = queue.pollFirst();
                    currentLevel.addLast(currNode.val);
                    if(currNode.left!=null) queue.offerLast(currNode.left);
                    if(currNode.right!=null) queue.offerLast(currNode.right);
                }else{
                    TreeNode currNode = queue.pollLast();
                    currentLevel.addLast(currNode.val);
                    if(currNode.right!=null) queue.offerFirst(currNode.right);
                    if(currNode.left!=null) queue.offerFirst(currNode.left);
            
                }
            }
            reverse = !reverse;
            result.add(currentLevel);
        }
        return result;
    }
}