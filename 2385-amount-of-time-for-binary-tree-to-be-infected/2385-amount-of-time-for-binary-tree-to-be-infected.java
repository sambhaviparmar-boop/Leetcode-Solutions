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

    int timer = 0;

   public int Burn(TreeNode root , int start){

    if(root == null) return 0;

    if(root.val == start) return -1;

    int left = Burn(root.left  , start);
    int right = Burn(root.right  , start);

    if(left < 0){
        timer = Math.max(timer , Math.abs(left)+right);
        return left-1;
    }
    if(right < 0){
        timer = Math.max(timer ,  Math.abs(right) + left);
        return right-1;
    }
    return 1 + Math.max(left , right);
   }

   TreeNode find(TreeNode root , int start ){
     if(root == null) return null;

     if(root.val == start){
      return root; 
     }

    TreeNode left = find(root.left, start);

     if(left != null) return left;

     return find(root.right , start );
   }

   int height(TreeNode root){
    if(root == null) return 0;
    return 1 + Math.max(height(root.left) , height(root.right));
   }


    public int amountOfTime(TreeNode root, int start) {

        timer = 0;
       
        Burn(root , start);

        TreeNode burnNode = find(root , start);

        find(root, start );
  
        //height of tree
        int high = height(burnNode)-1;

        return Math.max(timer , high);
    }
}