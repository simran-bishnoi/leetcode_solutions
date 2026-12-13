/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if((root.left==null &&(root.right!=null && root.right.left==null && root.right.right==null)) 
        || (root.right==null &&(root.left!=null && root.left.left==null && root.left.right==null)))return root;
        List<TreeNode> arl1=new ArrayList<>();
        List<TreeNode> arl2=new ArrayList<>();

        pathOne(root,p,arl1);
        path(root,q,arl2);
        int i=0,j=0;

        while(i<arl1.size() && j<arl2.size() && (arl1.get(i)==arl2.get(j))){
            root=arl1.get(i);
            i++;
            j++;
        }
        return root;
       
    }
    public boolean pathOne(TreeNode root, TreeNode p, List<TreeNode>arl1){
        if(root==null)return false;
        arl1.add(root);
        if(root==p)return true;

        if(pathOne(root.left,p,arl1)|| pathOne(root.right,p,arl1))return true;
        arl1.remove(arl1.size()-1);
        return false;
    }
    public boolean path(TreeNode root, TreeNode p, List<TreeNode>arl1){
        if(root==null)return false;
        arl1.add(root);
        if(root==p)return true;

        if(path(root.left,p,arl1)|| path(root.right,p,arl1))return true;
        arl1.remove(arl1.size()-1);
        return false;
    }
}