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

   void inOrder(TreeNode root ,  ArrayList<Integer> ans){
     if(root == null) return;

     inOrder(root.left , ans);
     ans.add(root.val);
     inOrder(root.right , ans);
   }


    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> ans1 = new ArrayList<>();
         ArrayList<Integer> ans2 = new ArrayList<>();

         inOrder(root1 , ans1);
         inOrder(root2 , ans2);

         ArrayList<Integer> ans = new ArrayList<>();
         int i = 0;
         int j = 0;
         while(i < ans1.size() && j < ans2.size()){
            if(ans1.get(i) < ans2.get(j)){
                ans.add(ans1.get(i));
                i++;
            }
            else{
                ans.add(ans2.get(j));
                j++;
            }
         }

         while(i < ans1.size()){
            ans.add(ans1.get(i));
            i++;
         }
         while(j < ans2.size()){
            ans.add(ans2.get(j));
            j++;
         }

         return ans;

    }
}
    