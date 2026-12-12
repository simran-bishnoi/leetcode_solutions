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
        Map<Integer,Integer> map=new TreeMap<>();
        List<Integer>arl=new ArrayList<>();
        if(root==null)return arl;
        map.put(0,root.val);
        rSV(root.right, map, 1);
        lSV(root.left, map,1);

        for(Map.Entry<Integer,Integer> en:map.entrySet())arl.add(en.getValue());
        return arl;
    }
    public void rSV(TreeNode node ,  Map<Integer,Integer> map , int vd){
        if(node==null)return;

        if(!map.containsKey(vd))map.put(vd,node.val);
        rSV(node.right , map , vd+1);
        rSV(node.left , map , vd+1);
    }

    public void lSV(TreeNode node ,  Map<Integer,Integer> map , int vd){
        if(node==null)return;

        if(!map.containsKey(vd))map.put(vd,node.val);
        lSV(node.right , map , vd+1);
        lSV(node.left , map , vd+1);
    }
}