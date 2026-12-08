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
class Solution 
{
    Map<Integer,Integer> map=new HashMap<>();
    int idx=0;
    private TreeNode build(int[] preorder,int[] inorder,int startIndex,int endIndex)
    {
        if(idx>=preorder.length)
        return null;

        if(startIndex>endIndex)
           return null;

        TreeNode root=new TreeNode(preorder[idx]);
        idx++;
        int inorderIndex=map.get(root.val);

        root.left=build(preorder,inorder,startIndex,inorderIndex-1);
        root.right=build(preorder,inorder,inorderIndex+1,endIndex);

        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) 
    {
        for(int counter=0;counter<inorder.length;counter++)
        {
            map.put(inorder[counter],counter);
        }

        return build(preorder,inorder,0,inorder.length-1);
    }
}