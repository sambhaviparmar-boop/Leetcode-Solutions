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

    public TreeNode ArrayToBST(int[] nums, int s, int e, List<Integer> ans) {

        if (s > e)
            return null;

        int mid = s + (e - s) / 2;

        // Create root node
        TreeNode root = new TreeNode(nums[mid]);

        //left
        root.left = ArrayToBST(nums, s, mid - 1, ans);

        //right
        root.right = ArrayToBST(nums, mid + 1, e, ans);

        return root;

    }

    public TreeNode sortedArrayToBST(int[] nums) {
        List<Integer> ans = new ArrayList<>();

        return ArrayToBST(nums, 0, nums.length - 1, ans);

    }
}