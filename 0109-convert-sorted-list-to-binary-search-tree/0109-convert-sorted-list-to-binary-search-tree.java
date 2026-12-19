/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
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

    public TreeNode buildBST( ArrayList<Integer> tree , int s , int e){

        if(s > e) return null;

        int mid = s+(e-s+1)/2;

        TreeNode root = new TreeNode(tree.get(mid));

        root.left = buildBST(tree , s , mid-1);
        root.right = buildBST(tree , mid+1 , e);

        return root;
    }


    public TreeNode sortedListToBST(ListNode head) {
        ArrayList<Integer> tree = new ArrayList<>();

        while(head != null){
            tree.add(head.val);
            head = head.next;
        }

        return buildBST(tree , 0 , tree.size()-1);
    }
}