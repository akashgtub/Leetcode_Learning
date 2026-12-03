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
    int index;
    Map<Integer,Integer> map;
    public TreeNode build(int[] preorder,int start,int end){
        if(start>end){
            return null;
        }
        int root=preorder[index++];
        TreeNode node=new TreeNode(root);
        int inValIndex=map.get(root);
        node.left=build(preorder,start,inValIndex-1);
        node.right=build(preorder,inValIndex+1,end);
        return node;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        map=new HashMap<>();
        index=0;
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return build(preorder,0,inorder.length-1);
    }
}