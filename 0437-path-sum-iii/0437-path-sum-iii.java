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
    Map<Long,Integer> map;
    int ans;
    long pref;
    public void dfs(TreeNode root,int target){
        if(root==null){
            return;
        }
        pref+=root.val;
        ans+=map.getOrDefault(pref-target,0);
        map.put(pref,map.getOrDefault(pref,0)+1);
        if(root.left!=null){
            dfs(root.left,target);
        }
        if(root.right!=null){
            dfs(root.right,target);
        }
        map.put(pref,map.get(pref)-1);
        pref-=root.val;
    }
    public int pathSum(TreeNode root, int targetSum) {
        map=new HashMap<>();
        ans=0;
        pref=0;
        map.put(0L,1);
        dfs(root,targetSum);
        return ans;
    }
}