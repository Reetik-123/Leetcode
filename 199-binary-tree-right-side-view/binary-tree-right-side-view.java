/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}return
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
        // Queue<TreeNode> q = new LinkedList<>();
        // List<Integer> list = new ArrayList<>();
        // if(root==null){
        //     return list;
        // }
        // q.add(root);
        // while(!q.isEmpty()){
        //     int size = q.size();
        //     for(int i=0;i<size;i++){
        //         TreeNode curr = q.poll();
        //         if(i==size-1){
        //             list.add(curr.val);
        //         }
        //         if(curr.left!=null){
        //             q.add(curr.left);
        //         }
        //         if(curr.right!=null){
        //             q.add(curr.right);
        //         }
        //     }
        // }
        // return list;
        List<Integer> result = new ArrayList<>();
        rightViewDFS(root, 0, result);
        return result;
    }
    private  void rightViewDFS(TreeNode node, int level, List<Integer> result) {
        if (node == null) {
            return;
        }

        // If this is the first time reaching 'level', add the node's value
        if (level == result.size()) {
            result.add(node.val);
        }

        rightViewDFS(node.right, level + 1, result);
        rightViewDFS(node.left, level + 1, result);
    }
}