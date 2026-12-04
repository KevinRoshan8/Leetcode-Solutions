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
    int c;
    HashMap<Integer,Integer> x;
    public TreeNode buildTree( int[] inorder, int[] postorder) {
        x=new HashMap<>();
        c=inorder.length;
        for(int i=0;i<inorder.length;i++)
        x.put(inorder[i],i);
        return dfs(postorder,0,inorder.length-1);
    }
    TreeNode dfs(int p[],int l,int r){
        if(l>r)
        return null;
        TreeNode root=new TreeNode(p[--c]);
        int m=x.get(root.val);
        root.right=dfs(p,m+1,r);
        root.left=dfs(p,l,m-1);
        return root;
    }
}