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
    static class Info{
        TreeNode node;
        int row;
        int col;
        Info(TreeNode node,int row,int col){
            this.node=node;
            this.row=row;
            this.col=col;
        }
    }
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        if(root == null) return new ArrayList<>();
        //Column -> (row,value)
        TreeMap<Integer,List<int[]>> map = new TreeMap<>();
        Queue<Info> q = new LinkedList<>();
        q.add(new Info(root, 0, 0));
        while(!q.isEmpty()){
            Info curr = q.poll();

            TreeNode node = curr.node;
            int row = curr.row;
            int col = curr.col;

            map.putIfAbsent(col,new ArrayList<>());
            map.get(col).add(new int[]{row,node.val});

            if(node.left!=null){
                q.add(new Info(node.left,row+1,col-1));
            }
            if(node.right!=null){
                q.add(new Info(node.right,row+1,col+1));
            }
            
        }
        List<List<Integer>> ans = new ArrayList<>();
        for(List<int[]> list : map.values()){
            Collections.sort(list,(a,b)->{
                if(a[0]!=b[0]){
                    return a[0]-b[0];
                }
                return a[1]-b[1];
            });
             List<Integer> temp = new ArrayList<>();

            for (int[] arr : list) {
                temp.add(arr[1]);
            }

            ans.add(temp);
        }
        return ans;
    }
}