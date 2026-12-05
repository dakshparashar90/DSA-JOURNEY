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
    int max;
    public void dfs(TreeNode root,int i,int l,ArrayList<Integer>list){
            if(root==null)return;

            if(list.size()==l){
                list.add(i);
            }
            else{
                max=Math.max(max,i-list.get(l)+1);
            }

            dfs(root.left,2*i+1,l+1,list);
            dfs(root.right,2*i+2,l+1,list);
    }
    public int widthOfBinaryTree(TreeNode root) {
         if(root==null)return 0;
        max=1;
        ArrayList<Integer>list=new ArrayList<>();
        dfs(root,0,0,list);
        return max;
    }
}