class Solution {

   public boolean fun(int[] nums , int i , Boolean[] dp){
      if(i == nums.length-1) return true;

      if(dp[i] != null) return dp[i];

      boolean ans = false;
      for(int j = 1 ; j <= nums[i] ; j++){
        ans = fun(nums , i+j , dp);

        if(ans) break;
      }
      return dp[i] = ans;
   }


    public boolean canJump(int[] nums) {
        Boolean[] dp = new Boolean[nums.length+1];
        return fun(nums , 0 , dp);
    }
}