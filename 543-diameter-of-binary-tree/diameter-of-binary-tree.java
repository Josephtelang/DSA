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
    public class Info{
        int height;
        int dia;
        Info(int height,int dia){
            this.height = height;
            this.dia = dia;
        }
    }

    public Info diameter(TreeNode root){
        if(root == null){
            return new Info(0,0);
        }
        
        Info leftInfo  = diameter(root.left);
        Info rightInfo = diameter(root.right);

        int dia = Math.max(Math.max(leftInfo.dia,rightInfo.dia),leftInfo.height + rightInfo.height );
        int height = Math.max(leftInfo.height,rightInfo.height) + 1;

        return new Info(height,dia);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        Info resultInfo = diameter(root);
        return resultInfo.dia;


    }
}