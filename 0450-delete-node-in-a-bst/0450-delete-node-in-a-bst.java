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
    public TreeNode deleteNode(TreeNode root, int key) {
        
        //base case
        if(root == null) return null;

        //search for key
        if(key > root.val){
           root.right = deleteNode(root.right , key);
        }

        else if(key < root.val){
            root.left = deleteNode(root.left , key);
        }

       // node dhundna
        else{
        
          // Case 1: Both children exist
           if(root.left != null && root.right != null){
             int max = findMax(root.left);
             root.val = max;

             root.left = deleteNode( root.left, max);

            
           }       
 // Case 2: Only left child exists OR no children
        else if(root.left != null){
            return root.left;
        }


     // Case 3: Only right child exists OR no children
        else{
            return root.right;
        }
        }
        return root;
    }

    int findMax(TreeNode root){
      

        while(root.right != null){
          
            root = root.right;
        }  

        return root.val;
}
}