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
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        
        //find all the parent nodes in hashmap
        HashMap<TreeNode,TreeNode> map=new HashMap<>();
        Queue<TreeNode>q=new LinkedList<>();
        findParent(root,map,q);

        Set<TreeNode>visited=new HashSet<>();
        Queue<TreeNode>q1=new LinkedList<>();
        findNodes(target,k,visited,q1,map);

        List<Integer>ans=new ArrayList<>();
        while(!q1.isEmpty()){
            ans.add(q1.poll().val);
        }
        return ans;
    }
    public void findNodes(TreeNode target,int k, Set<TreeNode> vis, Queue<TreeNode>q,HashMap<TreeNode,TreeNode> map){
        q.add(target);
        int d=0;

        while(!q.isEmpty() && d!=k){
            int n=q.size();
            
            for(int i=0; i<n; i++){
                TreeNode node=q.poll();
                vis.add(node);
                //check for parent
                if(!vis.contains(map.get(node)) && (map.get(node))!=null){
                    q.add(map.get(node));
                }
                if(node.left!=null && !vis.contains(node.left))q.add(node.left);
                if(node.right!=null && !vis.contains(node.right))q.add(node.right);
            }
            d++;
        }
    }
    public void findParent(TreeNode root,HashMap<TreeNode,TreeNode> map,Queue<TreeNode>q){
        q.add(root);
        map.put(root,null);
        while(!q.isEmpty()){
            int n=q.size();
            for(int i=0; i<n; i++){
                TreeNode node=q.poll();
                if(node.left!=null){
                    q.add(node.left);
                    map.put(node.left,node);
                }
                if(node.right!=null){
                    q.add(node.right);
                    map.put(node.right,node);
                }
            }
        }
        }
}