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
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<int[]> arl=new ArrayList<>();
        dfs(arl,0,0,root);

        arl.sort((a,b)->{
            if(a[0]!=b[0])return Integer.compare(a[0],b[0]);
            if(a[1]!=b[1])return Integer.compare(a[1],b[1]);
            return Integer.compare(a[2],b[2]);
        });

        List<List<Integer>>res=new ArrayList<>();
        int prev=Integer.MIN_VALUE;

        for(int[]arr:arl){
            int col=arr[0], val=arr[2];
            if( col!=prev){
                res.add(new ArrayList<>());
                prev=col;
            }
            res.get(res.size()-1).add(val);
        }
        return res;
    }
    public void dfs(List<int[]> arl, int col, int row, TreeNode root){
        if(root==null)return;
        
        arl.add(new int[]{col,row,root.val});
        dfs(arl, col-1,row+1,root.left);
        dfs(arl, col+1,row+1,root.right);
    }
}