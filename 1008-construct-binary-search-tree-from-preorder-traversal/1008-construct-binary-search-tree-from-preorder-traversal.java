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

    int i=0;

    TreeNode BST(int[] preorder ,  int lower , int upper){

        if(i == preorder.length || preorder[i] < lower || preorder[i] > upper){
            return null;
        }


        TreeNode root = new TreeNode(preorder[i]);
        
        i++;
        root.left = BST(preorder ,  lower , root.val);

        root.right = BST(preorder ,  root.val , upper);

        return root;
    }




    public TreeNode bstFromPreorder(int[] preorder) {

      i = 0;

     return  BST(preorder ,  Integer.MIN_VALUE , Integer.MAX_VALUE); 
    }
}